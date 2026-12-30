/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.AccesoDatosException;
import dao.EstudianteDAO;
import java.util.ArrayList;
import modelo.EstadoPersona;
import modelo.Estudiante;
import modelo.Nivel;
/**
 *
 * @author joeld
 */
public class EstudianteService {
    private final EstudianteDAO estudianteDAO;

    public EstudianteService(EstudianteDAO estudianteDAO) {
        this.estudianteDAO = estudianteDAO;
    }
    
    public ArrayList<Estudiante> listar() throws AccesoDatosException {
        return estudianteDAO.listar();
    }
    
    public ArrayList<Estudiante> filtrar(String texto) throws AccesoDatosException {
        return estudianteDAO.filtrar(texto);
    }
    
    public Estudiante buscarPorId(int idEstudiante) throws AccesoDatosException {
        return estudianteDAO.buscarPorId(idEstudiante);
    }
    
    public Estudiante buscarPorCorreo(String correo) throws AccesoDatosException {
        return estudianteDAO.buscarPorCorreo(correo);
    }
    
    public void registrarEstudiante(Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        String nombreLimpio = e.getNombre().trim();
        String correoLimpio = e.getCorreo().trim();
        String telefonoLimpio = e.getTelefono().trim();
        
        if(nombreLimpio.isEmpty())
            throw new ReglaNegocioException("El nombre no puede estar vacio");
        
        if(correoLimpio.isEmpty())
            throw new ReglaNegocioException("El correo no puede estar vacio");
        
        if(telefonoLimpio.isEmpty())
            throw new ReglaNegocioException("El telefono no puede estar vacio");
        
        Estudiante estudianteEncontrado = estudianteDAO.buscarPorCorreo(correoLimpio);
        
        if(estudianteEncontrado != null)
            throw new ReglaNegocioException("Ya existe un estudiante con ese correo");
        
        if(!correoLimpio.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new ReglaNegocioException("Correo Invalido. Escribe nuevamente tu correo");
        
        
        if(!estudianteDAO.insertar(new Estudiante(nombreLimpio, correoLimpio, 
                telefonoLimpio, e.getNivel(), e.getTipo())))
            throw new ReglaNegocioException("No se pudo registrar el Estudiante.");
            
    }
    
    public void actualizarEstudiante(Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        String nombreLimpio = e.getNombre().trim();
        String correoLimpio = e.getCorreo().trim();
        String telefonoLimpio = e.getTelefono().trim();
        
        if(nombreLimpio.isEmpty())
            throw new ReglaNegocioException("El nombre no puede estar vacio");
        
        if(correoLimpio.isEmpty())
            throw new ReglaNegocioException("El correo no puede estar vacio");
        
        if(telefonoLimpio.isEmpty())
            throw new ReglaNegocioException("El telefono no puede estar vacio");
        
        Estudiante estudianteEncontrado = estudianteDAO.buscarPorCorreo(correoLimpio);
        
        if(estudianteEncontrado != null && estudianteEncontrado.getId() != e.getId())
            throw new ReglaNegocioException("Ya existe un estudiante con ese correo");
        
        if(!(correoLimpio.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")))
            throw new ReglaNegocioException("Correo Invalido. Escribe nuevamente tu correo");
        
        e.setNombre(nombreLimpio);
        e.setCorreo(correoLimpio);
        e.setTelefono(telefonoLimpio);
        
        if(!estudianteDAO.actualizar(e))
            throw new ReglaNegocioException("No se pudo actualizar el Estudiante.");
    }
    
    public void desactivar(EstadoPersona estadoNuevo, Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        if(e.getEstado().equals(EstadoPersona.INACTIVO))
            throw new ReglaNegocioException("No puede desactivar un estudiante inactivo");
        
        if(!estudianteDAO.cambiarEstado(estadoNuevo, e))
            throw new ReglaNegocioException("No se pudo actualizar el estado.");
    }
    
    public void reactivar(EstadoPersona estadoNuevo, Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        if(e.getEstado().equals(EstadoPersona.ACTIVO))
            throw new ReglaNegocioException("No puede activar un estudiante activo");
        
        if(!estudianteDAO.cambiarEstado(estadoNuevo, e))
            throw new ReglaNegocioException("No se pudo actualizar el estado.");
    }
    
    public void subirIntermedio(Nivel nivelNuevo, Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        if(nivelNuevo.equals(e.getNivel()))
            throw new ReglaNegocioException("Ya es Intermedio.");
        
        if(e.getNivel().equals(Nivel.INTERMEDIO) && nivelNuevo.equals(Nivel.PRINCIPIANTE))
            throw new ReglaNegocioException("Un Estudiante intermedio no puede pasar a Principiante");
        
        
        if(!estudianteDAO.subirNivel(nivelNuevo, e))
            throw new ReglaNegocioException("No se pudo subir de Nivel.");
    }
    
     public void subirAvanzado(Nivel nivelNuevo, Estudiante e) throws ReglaNegocioException, AccesoDatosException {
        if(e.getNivel().equals(Nivel.PRINCIPIANTE))
                throw new ReglaNegocioException("Un Estudiante Principiante no puede pasar a Avanzado");
            
        if(nivelNuevo.equals(e.getNivel()))
            throw new ReglaNegocioException("Ya es Avanzado.");
        
        if(e.getNivel().equals(Nivel.AVANZADO) && nivelNuevo.equals(Nivel.PRINCIPIANTE))
            throw new ReglaNegocioException("Un Estudiante avanzado no puede pasar a Principiante");
        
        if(e.getNivel().equals(Nivel.AVANZADO) && nivelNuevo.equals(Nivel.INTERMEDIO))
            throw new ReglaNegocioException("Un Estudiante avanzado no puede pasar a Intermedio");
        
        if(!estudianteDAO.subirNivel(nivelNuevo, e))
            throw new ReglaNegocioException("No se pudo subir de Nivel.");
    }
}
