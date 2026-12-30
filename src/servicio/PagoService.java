/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.AccesoDatosException;
import dao.EstudianteDAO;
import dao.PagoDAO;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Estudiante;
import modelo.Pago;

/**
 *
 * @author joeld
 */
public class PagoService {
    private final PagoDAO pagoDAO;
    private final EstudianteDAO estudianteDAO;

    public PagoService(PagoDAO pagoDAO, EstudianteDAO estudianteDAO) {
        this.pagoDAO = pagoDAO;
        this.estudianteDAO = estudianteDAO;
    }
    
    public ArrayList<Pago> mostrarPagos() throws AccesoDatosException {
        return pagoDAO.listar();
    }
    
    public ArrayList<Pago> mostrarPagosEstudiante(int idEstudiante) throws ReglaNegocioException, AccesoDatosException {
        Estudiante encontrado = estudianteDAO.buscarPorId(idEstudiante);
        
        if(encontrado == null)
            throw new ReglaNegocioException("No se encontro el estudiante");
        
        return pagoDAO.obtenerPagosEstudiante(encontrado.getId());
    }
    
    public ArrayList<Pago> mostrarPagosEstudiante(String correo) throws ReglaNegocioException, AccesoDatosException {
        
        return pagoDAO.obtenerPagosCorreoEstudiante(correo);
    }
    
    public void registrarPago(Pago p) throws ReglaNegocioException, AccesoDatosException{
        Estudiante estudianteEncontrado = estudianteDAO.buscarPorId(p.getEstudiante().getId());
        
        if(estudianteEncontrado == null)
           throw new ReglaNegocioException("No se encontro el estudiante.");
        
        if(p.getMonto().compareTo(BigDecimal.ZERO) <= 0)
            throw new ReglaNegocioException("El monto debe mayor a cero.");
        
        if(!pagoDAO.insertar(p))
            throw new AccesoDatosException("No se pudo registrar el pago.");
    }
}
