/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.EstudianteDAO;
import dao.InstrumentoDAO;
import dao.ProfesorDAO;
import dao.AccesoDatosException;
import dao.ClaseDAO;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import modelo.Clase;
import modelo.EstadoClase;
import modelo.Estudiante;
import modelo.Profesor;
import modelo.Instrumento;
/**
 *
 * @author joeld
 */
public class ClaseService {
    private final EstudianteDAO estuDAO;
    private final ProfesorDAO proDAO;
    private final InstrumentoDAO insDAO;
    private final ClaseDAO claseDAO;

    public ClaseService(ClaseDAO claseDAO, EstudianteDAO estuDAO, ProfesorDAO proDAO, InstrumentoDAO insDAO) {
        this.estuDAO = estuDAO;
        this.proDAO = proDAO;
        this.insDAO = insDAO;
        this.claseDAO = claseDAO;
    }
    
    public void programar(Estudiante e, Profesor p, Instrumento i, LocalDate fecha, int duracion, LocalTime horaInicio)throws ReglaNegocioException, AccesoDatosException {
        Estudiante eBaseDatos = estuDAO.buscarPorId(e.getId());
        
        if(eBaseDatos == null)
            throw new ReglaNegocioException("No existe ese Estudiante.");
        
        Profesor pBaseDatos = proDAO.buscarPorId(p.getId());
        
        if(pBaseDatos == null)
            throw new ReglaNegocioException("No existe ese profesor.");
        
        Instrumento insBaseDatos = insDAO.buscarPorId(i.getId());
        
        if(insBaseDatos == null)
            throw new ReglaNegocioException("No existe ese instrumento.");
        
        if(!(ensenaInstrumento(insBaseDatos, pBaseDatos)))
            throw new ReglaNegocioException("El profesor no ensenia ese instrumento.");
        
        if(fecha == null)
            throw new ReglaNegocioException("La fecha no puede estar vacia.");
        
        if(duracion <= 0)
            throw new ReglaNegocioException("La duracion no puede ser menor o igual que cero");
        
        if(!(duracion == 30 || duracion == 45 || duracion == 60))
            throw new ReglaNegocioException("La duracion solo puede ser de 30, 45 o 60");
        
        if(horaInicio == null)
            throw new ReglaNegocioException("La fecha no puede estar vacia");
        
        ArrayList<Clase> clasesEs = obtenerClasesProgramadasEstudiante(e.getId(), fecha);
        
        Clase claseProgramada = chocaConClaseProgramada(horaInicio, duracion, clasesEs);
        if(claseProgramada != null && claseProgramada.getEstado().equals(EstadoClase.PROGRAMADA))
            throw new ReglaNegocioException("Ya hay una clase en esa hora");
        
        ArrayList<Clase> clasesPro = obtenerClasesProgramadasProfesor(duracion, fecha);
        
        if(chocaConClaseProgramada(horaInicio, duracion, clasesPro) != null)
            throw new ReglaNegocioException("el profesor ya tiene una clase en ese horario.");
        
        if(!claseDAO.insertar(new Clase(eBaseDatos, pBaseDatos, insBaseDatos, fecha, horaInicio, duracion)))
            throw new AccesoDatosException("No se pudo programar la clase.");
        
    } // fin del metodo Programar
    
    public void cancelarClase(int idClase) throws ReglaNegocioException, AccesoDatosException {
        Clase claseEncontrada = claseDAO.buscarPorId(idClase);
        
        if(claseEncontrada == null) 
            throw new ReglaNegocioException("No se encontro la clase");
        
        if(!(claseEncontrada.getEstado().equals(EstadoClase.PROGRAMADA)))
            throw new ReglaNegocioException("No se puede cancelar una clase que este Cancelada o Realizada.");
        
        claseEncontrada.setMontoCobrado(calcularMontoCobrado(claseEncontrada));
        
        claseEncontrada.setEstado(EstadoClase.CANCELADA);
        
        if(!claseDAO.actualizar(claseEncontrada))
            throw new AccesoDatosException("No se pudo actualizar el estado de la clase");
    }
    
    public ArrayList<Clase> obtenerClasesProgramadasEstudiante(int idEstudiante, LocalDate fecha) throws AccesoDatosException {
        return claseDAO.listarClasesProgramadasEstudiante(idEstudiante, fecha);
    }
    
    public ArrayList<Clase> obtenerClasesProgramadasProfesor(int idProfesor, LocalDate fecha) throws AccesoDatosException {
        return claseDAO.listarClasesProgramadasProfesor(idProfesor, fecha);
    }
    
    private Clase chocaConClaseProgramada(LocalTime horaInicio, int duracionNueva, ArrayList<Clase> clasesProgramadas) {
        LocalTime horaFinNuevo = horaInicio.plusMinutes(duracionNueva);
        Clase claseChoca = null;
        
        for (Clase clasesProgramada : clasesProgramadas) {
            LocalTime horaFinClase = clasesProgramada.getHoraInicio().plusMinutes(clasesProgramada.getDuracion());
            
            if(horaInicio.isBefore(horaFinClase) 
                && clasesProgramada.getHoraInicio().isBefore(horaFinNuevo)) {
                 claseChoca = clasesProgramada;
            }
        }
        
        return claseChoca;
    }
    
    private boolean ensenaInstrumento(Instrumento i, Profesor p) throws AccesoDatosException {
        
        for (Instrumento instu : proDAO.listarInstrumentosProfesor(p)) {
                if(i.getId() == instu.getId())
                    return true;
        }
        
        return false;
    }
    
    private BigDecimal calcularMontoCobrado(Clase e) {
        LocalDate inicio = e.getFecha();
        LocalDate horaCancelacion = LocalDate.now();
        BigDecimal montoCobrado = BigDecimal.ZERO;
        
        
        if(!horaCancelacion.isBefore(inicio.plusDays(1))) {
            double calculoMonto = (e.getProfesor().getTarifaHora().doubleValue() * (e.getDuracion() / 60)) * 0.5;
            montoCobrado = new BigDecimal(calculoMonto);
        }
        
        return montoCobrado;
    }
}
