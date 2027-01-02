package servicio;

import dao.EstudianteDAO;
import dao.InstrumentoDAO;
import dao.ProfesorDAO;
import dao.AccesoDatosException;
import dao.ClaseDAO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.EnumSet;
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
    
    enum diasClase {
        LUNES,
        MARTES,
        MIERCOLES,
        JUEVES,
        VIERNES,
        SABADO
    }
    
    private static final LocalTime HORA_APERTURA = LocalTime.parse("08:00:00");
    private static final LocalTime HORA_CIERRE = LocalTime.parse("18:00:00");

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
    
    public ArrayList<Clase> filtrar(String texto) throws AccesoDatosException {
        return claseDAO.filtrar(texto);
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
        if(e == null)
            throw new ReglaNegocioException("No existe ese Estudiante.");
        
        if(salService.calcularSaldo(e.getId()).compareTo(BigDecimal.ONE) > 1000)
            throw new ReglaNegocioException("No puedes programar clases. Cancela tu saldo pendiente.");
        
        Profesor pBaseDatos = proDAO.buscarPorCorreo(p.getCorreo().trim());
        
        if(pBaseDatos == null)
            throw new ReglaNegocioException("No existe ese profesor.");
        
        Instrumento insBaseDatos = insDAO.buscarPorId(i.getId());
        
        if(insBaseDatos == null)
            throw new ReglaNegocioException("No existe ese instrumento.");
        
        if(!(ensenaInstrumento(insBaseDatos, pBaseDatos)))
            throw new ReglaNegocioException("El profesor no ensenia ese instrumento.");
        
        validarDuracion(duracion);
        
        validarHorario(fecha, horaInicio, duracion);
        
        ArrayList<Clase> clasesEs = obtenerClasesProgramadasEstudiante(e.getId(), fecha, EstadoClase.PROGRAMADA);
        
        if(hayTraslape(horaInicio, duracion, clasesEs))
            throw new ReglaNegocioException("Ya hay una clase en esa hora");
        
        ArrayList<Clase> clasesPro = obtenerClasesProgramadasProfesor(pBaseDatos.getId(), fecha, EstadoClase.PROGRAMADA);
        
        if(hayTraslape(horaInicio, duracion, clasesPro)) {
            // System.out.println("EQNTRO AQUI POR VALIDCACION DEL PROFESOR CLASES");
            throw new ReglaNegocioException("el profesor ya tiene una clase en ese horario.");
        }
        
        if(!claseDAO.insertar(new Clase(e, pBaseDatos, insBaseDatos, fecha, horaInicio, duracion)))
            throw new AccesoDatosException("No se pudo programar la clase.");
        
    } // fin del metodo Programar
    
    public void reprogramar(int idClase, LocalDate fecha, LocalTime hora, int duracion) throws ReglaNegocioException, AccesoDatosException {
        Clase claseEncontrada = claseDAO.buscarPorId(idClase);
        
        if(claseEncontrada == null)
            throw new ReglaNegocioException("No se encontro la clase");
        
        validarDuracion(duracion);
        
        validarHorario(fecha, hora, duracion);
        
        ArrayList<Clase> clasesEs = obtenerClasesProgramadasEstudiante(idClase, fecha, EstadoClase.PROGRAMADA);
        
        if(hayTraslape(idClase, hora, duracion, clasesEs))
                throw new ReglaNegocioException("El estudiante ya tiene una clase a esa hora.");
        
        ArrayList<Clase> clasesPro = 
                obtenerClasesProgramadasProfesor(claseEncontrada.getProfesor().getId(), fecha, EstadoClase.PROGRAMADA);
        
        if(hayTraslape(idClase, hora, idClase, clasesPro))
            throw new ReglaNegocioException("El profesor tiene una clase a esa hora.");
        
        if(!claseDAO.reprogramarClase(idClase, fecha, EstadoClase.PROGRAMADA, hora));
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
        
        claseEncontrada.setMontoCobrado(calcularMontoCobradoRealizada(claseEncontrada));
        
        if(!(claseDAO.marcarRealizadaClase(claseEncontrada.getId(), EstadoClase.REALIZADA, claseEncontrada.getMontoCobrado())))
            throw new AccesoDatosException("No se pudo cmabiar el estado de la clase.");
    }
 
     /* ===================================
        METODOS PRIVADOS
       ===================================
    */
    
    private boolean hayTraslape(LocalTime horaInicio, int duracionNueva, ArrayList<Clase> clasesProgramadas) {
        LocalTime horaFinNuevo = horaInicio.plusMinutes(duracionNueva);
        
        
        for (Clase clasesProgramada : clasesProgramadas) {
            LocalTime horaFinClase = clasesProgramada.getHoraInicio().plusMinutes(clasesProgramada.getDuracion());
            
            if(clasesProgramada.getEstado().equals(EstadoClase.PROGRAMADA)) {
                
                if(horaInicio.isBefore(horaFinClase) 
                    && clasesProgramada.getHoraInicio().isBefore(horaFinNuevo)) {
                    // System.out.println("ENTRO POR AQUI VALIDACION DE HORA INICIO");
                     return true;
                }
            }
        }
        
        return false;
    }
    
     private boolean hayTraslape(int idClase, LocalTime horaInicio, int duracionNueva, ArrayList<Clase> clasesProgramadas) {
        LocalTime horaFinNuevo = horaInicio.plusMinutes(duracionNueva);
        
        
        for (Clase clasesProgramada : clasesProgramadas) {
            LocalTime horaFinClase = clasesProgramada.getHoraInicio().plusMinutes(clasesProgramada.getDuracion());
            
            if(clasesProgramada.getEstado().equals(EstadoClase.PROGRAMADA)
                && clasesProgramada.getId() != idClase) {
                
                if(horaInicio.isBefore(horaFinClase) 
                    && clasesProgramada.getHoraInicio().isBefore(horaFinNuevo)) {
                    // System.out.println("ENTRO POR AQUI VALIDACION DE HORA INICIO");
                     return true;
                }
            }
        }
        
        return false;
    }
    
    
    public boolean ensenaInstrumento(Instrumento i, Profesor p) throws AccesoDatosException {
        
        for (Instrumento instu : proDAO.listarInstrumentosProfesor(p.getId())) {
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
    
    private void validarHorario(LocalDate fecha, LocalTime hora, int duracion) throws ReglaNegocioException {
        if(fecha == null)
            throw new ReglaNegocioException("La fecha no puede estar vacia.");
        
        if(fecha.isBefore(LocalDate.now()))
            throw new ReglaNegocioException("Debe ser una fecha futura.");
        
         if(hora == null)
            throw new ReglaNegocioException("La hora no puede estar vacia");
        
        LocalTime horaFin = hora.plusMinutes(duracion);
        
        if(fecha.getDayOfWeek().equals(DayOfWeek.SUNDAY))
            throw new ReglaNegocioException("No se puede programar para domingo.");
        
        if(hora.isBefore(HORA_APERTURA))
            throw new ReglaNegocioException("clase debe de empezar a las 8:00 o mas.");
        
        if(horaFin.isAfter(HORA_CIERRE))
            throw new ReglaNegocioException("La clase no puede terminar despues de la hora de cierre.");
    }
    
    private void validarDuracion(int duracion) throws ReglaNegocioException {
        if(!(duracion == 30 || duracion == 45 || duracion == 60))
            throw new ReglaNegocioException("La duracion solo puede ser de 30, 45 o 60");
    }
}
