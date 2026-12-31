package servicio;

import dao.AccesoDatosException;
import dao.InstrumentoDAO;
import dao.ProfesorDAO;
import java.math.BigDecimal;
import modelo.EstadoPersona;
import modelo.Instrumento;
import java.util.ArrayList;
import modelo.Profesor;

/**
 *
 * @author joeld
 */
public class ProfesorService {
    private final ProfesorDAO profesorDAO;
    private final InstrumentoDAO instrumentoDAO;

    public ProfesorService(ProfesorDAO profesorDAO, InstrumentoDAO instrumentoDAO) {
        this.profesorDAO = profesorDAO;
        this.instrumentoDAO = instrumentoDAO;
    }
    
    public ArrayList<Profesor> listar() throws AccesoDatosException {
        return profesorDAO.listar();
    }
    
    public ArrayList<Profesor> filtrar(String texto) throws AccesoDatosException {
        return profesorDAO.filtrar(texto);
    }
    
    public Profesor buscarPorId(int idProfesor) throws AccesoDatosException {
        return profesorDAO.buscarPorId(idProfesor);
    }
    
    public Profesor buscarPorCorreo(String correo) throws AccesoDatosException {
        return profesorDAO.buscarPorCorreo(correo);
    }
    
    public void registrarProfesor(Profesor p) throws ReglaNegocioException, AccesoDatosException {
        String nombreLimpio = p.getNombre().trim();
        String correoLimpio = p.getCorreo().trim();
        String telefonoLimpio = p.getTelefono().trim();
        
        if(nombreLimpio.isEmpty())
            throw new ReglaNegocioException("El nombre no puede estar vacio.");
        
        if(correoLimpio.isEmpty())
            throw new ReglaNegocioException("El correo no puede estar vacio.");
        
        if(telefonoLimpio.isEmpty())
            throw new ReglaNegocioException("El telefono no puede estar vacio.");
        
        Profesor profesorEcontrado = profesorDAO.buscarPorCorreo(correoLimpio);
        
        if(profesorEcontrado != null)
            throw new ReglaNegocioException("Ya existe un Profesor con ese email");
        
        if(!correoLimpio.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new ReglaNegocioException("Correo Invalido. Vuelva a Intentarlo.");
        
        if(p.getTarifaHora().compareTo(BigDecimal.ZERO) <= 0)
            throw new ReglaNegocioException("La tarifa no puede ser menor o igual que cero");
        
        if(!profesorDAO.insertar(new Profesor(nombreLimpio, correoLimpio, telefonoLimpio, p.getTarifaHora())))
            throw new ReglaNegocioException("No se pudo registrar el profesor.");
    }
    
    public void actualizarProfesor(Profesor p) throws ReglaNegocioException, AccesoDatosException {
        Profesor encontrado = profesorDAO.buscarPorId(p.getId());
        
        if( encontrado == null)
            throw new ReglaNegocioException("No existe ese profesor");
        
        String nombreLimpio = p.getNombre().trim();
        String correoLimpio = p.getCorreo().trim();
        String telefonoLimpio = p.getTelefono().trim();
        
        if(nombreLimpio.isEmpty())
            throw new ReglaNegocioException("El nombre no puede estar vacio.");
        
        if(correoLimpio.isEmpty())
            throw new ReglaNegocioException("El correo no puede estar vacio.");
        
        if(telefonoLimpio.isEmpty())
            throw new ReglaNegocioException("El telefono no puede estar vacio.");
        
         if(!correoLimpio.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new ReglaNegocioException("Correo Invalido. Vuelva a Intentarlo.");
        
        Profesor profesorEncontradoCorreo = profesorDAO.buscarPorCorreo(correoLimpio);
        
        if(profesorEncontradoCorreo != null && profesorEncontradoCorreo.getId() != p.getId())
            throw new ReglaNegocioException("Ya existe un Profesor con ese email");
        
        encontrado.setNombre(nombreLimpio);
        encontrado.setCorreo(correoLimpio);
        encontrado.setTelefono(telefonoLimpio);
        
        if(!profesorDAO.actualizar(encontrado))
            throw new ReglaNegocioException("No se pudo actualizar el profesor.");
    }
    
    
    
    
    
    public void actualizarTarifaHora(Profesor p, BigDecimal nuevaTarifa) throws ReglaNegocioException, AccesoDatosException {
        if(nuevaTarifa.compareTo(BigDecimal.ZERO) <= 0)
            throw new ReglaNegocioException("La nueva tarifa no puede ser menor o igual que cero");
        
        if(excedeLimiteDigitos(nuevaTarifa))
            throw new ReglaNegocioException("El numero es muy grande.");
        
        if(!profesorDAO.actualizarTarifaHora(nuevaTarifa, p))
            throw new ReglaNegocioException("No se pudo actualizar la tarifa.");
    }
    
    
    
    
    
    private boolean excedeLimiteDigitos(BigDecimal valor) {
        if(valor == null)
            return false;
        
        BigDecimal normalizado = valor.stripTrailingZeros();
        
        int scale = normalizado.compareTo(BigDecimal.ZERO) == 0 ? 0 : Math.max(0, normalizado.scale());
        
        int presicion = normalizado.compareTo(BigDecimal.ZERO) == 0 ? 1 : normalizado.precision();
        
        int enteros = presicion - scale;
        int maxEnteros = 10 - 2;
        
        return scale > 2 || enteros > maxEnteros;
    }
    
    
    
    
    
     public void desactivar(EstadoPersona estadoNuevo, Profesor p) throws ReglaNegocioException, AccesoDatosException {
        Profesor encontrado = profesorDAO.buscarPorId(p.getId());
        
        if( encontrado == null)
            throw new ReglaNegocioException("No existe ese profesor");
         
        if(encontrado.getEstado().equals(EstadoPersona.INACTIVO))
            throw new ReglaNegocioException("No puede desactivar un profesor inactivo");
        
        if(!profesorDAO.cambiarEstado(estadoNuevo, encontrado))
            throw new ReglaNegocioException("No se pudo actualizar el estado.");
    }
     
     
    
    
    public void reactivar(EstadoPersona estadoNuevo, Profesor p) throws ReglaNegocioException , AccesoDatosException{
        Profesor encontrado = profesorDAO.buscarPorId(p.getId());
        
        if( encontrado == null)
            throw new ReglaNegocioException("No existe ese profesor");
        
        if(encontrado.getEstado().equals(EstadoPersona.ACTIVO))
            throw new ReglaNegocioException("No puede activar un profesor activo");
        
        if(!profesorDAO.cambiarEstado(estadoNuevo != EstadoPersona.ACTIVO ? EstadoPersona.ACTIVO : estadoNuevo, encontrado))
            throw new ReglaNegocioException("No se pudo actualizar el estado.");
    }
    
    
    
    
    public void asignarInstrumento(Profesor p, Instrumento i)throws ReglaNegocioException, AccesoDatosException{
        Profesor profesorEncontrado = profesorDAO.buscarPorId(p.getId());
        
        if(profesorEncontrado == null)
            throw new ReglaNegocioException("El profesor no existe.");
        
        Instrumento instrumentoEncontrado = instrumentoDAO.buscarPorId(i.getId());
        
        if(instrumentoEncontrado == null)
            throw new ReglaNegocioException("El instrumento No existe.");
        
        if(instrumentoAsignado(p.getId(), i))
            throw new ReglaNegocioException("El instrumento ya esta Asignado.");
        
        if(!profesorDAO.asignarInstrumento(p, i))
            throw new ReglaNegocioException("No se pudo Asignar el Instrumento.");
    }
    
    private boolean instrumentoAsignado(int idProfesor, Instrumento i) throws AccesoDatosException, ReglaNegocioException {
        for (Instrumento instrumento : profesorDAO.listarInstrumentosProfesor(idProfesor)) {
            if(instrumento.getId() == i.getId())
                return true;
        }
        
        return false;
    }
    
    public ArrayList<Instrumento> listarinstrumento(int idProfesor) throws AccesoDatosException, ReglaNegocioException {
        ArrayList<Instrumento> instrumentos = new ArrayList<>();
        for (Instrumento instrumento : profesorDAO.listarInstrumentosProfesor(idProfesor)) {
                instrumentos.add(instrumento);
        }
        
        return instrumentos;
    }
}
