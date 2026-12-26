package servicio;

import dao.EstudianteDAO;
import dao.InstrumentoDAO;
import dao.ProfesorDAO;
import dao.AccesoDatosException;
import dao.ClaseDAO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import modelo.Clase;
import modelo.EstadoClase;
import modelo.Estudiante;
import modelo.Profesor;
import modelo.Instrumento;
import modelo.Tipo;
/**
 *
 * @author joeld
 */
public class ClaseService {
    private final EstudianteDAO estuDAO;
    private final ProfesorDAO proDAO;
    private final InstrumentoDAO insDAO;
    private final ClaseDAO claseDAO;
    private final SaldoService salService;

    public ClaseService(ClaseDAO claseDAO, EstudianteDAO estuDAO, ProfesorDAO proDAO, InstrumentoDAO insDAO, SaldoService salService) {
        this.estuDAO = estuDAO;
        this.proDAO = proDAO;
        this.insDAO = insDAO;
        this.claseDAO = claseDAO;
        this.salService = salService;
    }
    
     /* ===================================
            obtener y filtrar
       ===================================
    */
    
    public ArrayList<Clase> mostrarClases() throws AccesoDatosException {
        return claseDAO.listar();
    }
    
    public Clase buscarPorId(int idClase) throws AccesoDatosException {
        return claseDAO.buscarPorId(idClase);
    }
    
    public ArrayList<Clase> filtrarPorProfesor(int idProfesor) throws AccesoDatosException {
        return claseDAO.filtrarClasesProfesor(idProfesor);
    }
    
    public ArrayList<Clase> filtrarPorFecha(LocalDate fecha) throws AccesoDatosException {
        return claseDAO.filtrarClasesFecha(fecha);
    }
    
    public ArrayList<Clase> obtenerClasesProgramadasEstudiante(int idEstudiante, LocalDate fecha, EstadoClase estado) throws AccesoDatosException {
        return claseDAO.listarClasesEstadoEstudiante(idEstudiante, fecha, estado);
    }
    
    public ArrayList<Clase> obtenerClasesProgramadasProfesor(int idProfesor, LocalDate fecha, EstadoClase estado) throws AccesoDatosException {
        return claseDAO.listarClasesEstadoProfesor(idProfesor, fecha, estado);
    }
    
    /* ===================================
        Programar, Cancelar
       ===================================
    */
    
    public void programar(Estudiante e, Profesor p, Instrumento i, LocalDate fecha, int duracion, LocalTime horaInicio)throws ReglaNegocioException, AccesoDatosException {
        Estudiante eBaseDatos = estuDAO.buscarPorId(e.getId());
        
        if(eBaseDatos == null)
            throw new ReglaNegocioException("No existe ese Estudiante.");
        
        if(salService.calcularSaldo(eBaseDatos.getId()).compareTo(BigDecimal.ONE) > 1000)
            throw new ReglaNegocioException("No puedes programar clases. Cancela tu saldo pendiente.");
        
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
        
        ArrayList<Clase> clasesEs = obtenerClasesProgramadasEstudiante(eBaseDatos.getId(), fecha, EstadoClase.PROGRAMADA);
        
        if(chocaConClaseProgramada(horaInicio, duracion, clasesEs))
            throw new ReglaNegocioException("Ya hay una clase en esa hora");
        
        ArrayList<Clase> clasesPro = obtenerClasesProgramadasProfesor(duracion, fecha, EstadoClase.PROGRAMADA);
        
        if(chocaConClaseProgramada(horaInicio, duracion, clasesPro))
            throw new ReglaNegocioException("el profesor ya tiene una clase en ese horario.");
        
        if(!claseDAO.insertar(new Clase(eBaseDatos, pBaseDatos, insBaseDatos, fecha, horaInicio, duracion)))
            throw new AccesoDatosException("No se pudo programar la clase.");
        
    } // fin del metodo Programar
    
    public void reprogramar(int idClase, LocalDate fecha, LocalTime hora) throws ReglaNegocioException, AccesoDatosException {
        Clase claseEncontrada = claseDAO.buscarPorId(idClase);
        
        if(claseEncontrada == null)
            throw new ReglaNegocioException("No se encontro la clase");
        
        if(fecha == null)
            throw new ReglaNegocioException("La fecha no puede estar vacia.");
        
        if(hora == null)
            throw new ReglaNegocioException("La hora no puede estar vacia");
        
        if(fecha.isBefore(claseEncontrada.getFecha()))
            throw new ReglaNegocioException("La fecha debe ser mayor que la actual.");
        
        ArrayList<Clase> clasesEs = obtenerClasesProgramadasEstudiante(idClase, fecha, EstadoClase.PROGRAMADA);
        
        if(chocaConClaseProgramada(hora, idClase, clasesEs))
                throw new ReglaNegocioException("El estudiante ya tiene una clase a esa hora.");
        
        ArrayList<Clase> clasesPro = 
                obtenerClasesProgramadasProfesor(claseEncontrada.getProfesor().getId(), fecha, EstadoClase.PROGRAMADA);
        
        if(chocaConClaseProgramada(hora, idClase, clasesPro))
            throw new ReglaNegocioException("El profesor tiene una clase a esa hora.");
        
        if(!claseDAO.reprogramarClase(idClase, fecha, EstadoClase.REPROGRAMADA));
    }
    
    /*
        ======================================
            METODOS CANCELAR Y MARCAR REALIZAR
        ======================================
    */
    
    public void cancelarClase(int idClase) throws ReglaNegocioException, AccesoDatosException {
        Clase claseEncontrada = claseDAO.buscarPorId(idClase);
        
        if(claseEncontrada == null) 
            throw new ReglaNegocioException("No se encontro la clase");
        
        if(!(claseEncontrada.getEstado().equals(EstadoClase.PROGRAMADA)))
            throw new ReglaNegocioException("No se puede cancelar una clase que este Cancelada o Realizada.");
        
        claseEncontrada.setMontoCobrado(calcularMontoCobradoCancelacion(claseEncontrada));
        
        claseEncontrada.setEstado(EstadoClase.CANCELADA);
        
        if(!claseDAO.cancelarClase(claseEncontrada.getId(), EstadoClase.CANCELADA, claseEncontrada.getMontoCobrado()))
            throw new AccesoDatosException("No se pudo actualizar el estado de la clase");
        
    } // fin del metodo cancelarClase
    
    public void marcarRealizadaClase(int idClase) throws ReglaNegocioException, AccesoDatosException {
        Clase claseEncontrada = claseDAO.buscarPorId(idClase);
        
        if(claseEncontrada == null)
            throw new ReglaNegocioException("No se encontro la clase");
        
        if(!(claseEncontrada.getEstado().equals(EstadoClase.PROGRAMADA)))
            throw new ReglaNegocioException("No se puede marcar como realizada una clase que este Cancelada o Realizada.");
        
        System.out.println(claseEncontrada.getMontoCobrado().toString());
        claseEncontrada.setMontoCobrado(calcularMontoCobradoRealizada(claseEncontrada));
        System.out.println(claseEncontrada.getMontoCobrado().toString());
        if(!(claseDAO.marcarRealizadaClase(claseEncontrada.getId(), EstadoClase.REALIZADA, claseEncontrada.getMontoCobrado())))
            throw new AccesoDatosException("No se pudo cmabiar el estado de la clase.");
    }
 
     /* ===================================
        METODOS PRIVADOS
       ===================================
    */
    
    private boolean chocaConClaseProgramada(LocalTime horaInicio, int duracionNueva, ArrayList<Clase> clasesProgramadas) {
        LocalTime horaFinNuevo = horaInicio.plusMinutes(duracionNueva);
        
        
        for (Clase clasesProgramada : clasesProgramadas) {
            LocalTime horaFinClase = clasesProgramada.getHoraInicio().plusMinutes(clasesProgramada.getDuracion());
            
            if(horaInicio.isBefore(horaFinClase) 
                && clasesProgramada.getHoraInicio().isBefore(horaFinNuevo) && clasesProgramada.getEstado().equals(EstadoClase.PROGRAMADA)) {
                 return true;
            }
        }
        
        return false;
    }
    
    
    private boolean ensenaInstrumento(Instrumento i, Profesor p) throws AccesoDatosException {
        
        for (Instrumento instu : proDAO.listarInstrumentosProfesor(p)) {
                if(i.getId() == instu.getId())
                    return true;
        }
        
        return false;
    }
    
    private BigDecimal calcularMontoCobradoCancelacion(Clase e) {
        LocalDate inicio = e.getFecha();
        LocalDate horaCancelacion = LocalDate.now();
        BigDecimal montoCobrado = BigDecimal.ZERO;
        
        
        if(!horaCancelacion.isBefore(inicio.plusDays(1))) {
            double calculoMonto = (e.getProfesor().getTarifaHora().doubleValue() * (e.getDuracion() / 60)) * 0.5;
            montoCobrado = new BigDecimal(calculoMonto);
        }
        
        return montoCobrado;
    }
    
    private BigDecimal calcularMontoCobradoRealizada(Clase e) {
        BigDecimal tarifaHora = e.getProfesor().getTarifaHora();
        BigDecimal horas = 
                BigDecimal.valueOf(e.getDuracion()).divide(BigDecimal.valueOf(60), 6, RoundingMode.HALF_UP);
        
        if(e.getEstudiante().getTipo().equals(Tipo.BECADO))
            return tarifaHora.multiply(horas).setScale(2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(0.5));
        else
            return tarifaHora.multiply(horas).setScale(2, RoundingMode.HALF_UP);
    }
}
