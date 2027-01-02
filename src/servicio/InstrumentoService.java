/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import dao.AccesoDatosException;
import dao.InstrumentoDAO;
import java.util.ArrayList;
import modelo.Instrumento;

/**
 *
 * @author joeld
 */
public class InstrumentoService {
    private final InstrumentoDAO instrumentoDAO;

    public InstrumentoService(InstrumentoDAO instrumentoDAO) {
        this.instrumentoDAO = instrumentoDAO;
    }
    
    public ArrayList<Instrumento> mostrarInstrumentos() throws AccesoDatosException {
        return instrumentoDAO.listar();
    }
    
    public Instrumento buscarPorNombre(String nombre) throws AccesoDatosException {
        return instrumentoDAO.buscarPorNombre(nombre);
    }
    
    public void agregarInstrumento(String nombre) throws ReglaNegocioException, AccesoDatosException{
        
        String nombreLimpio = nombre.trim();
        
        if(nombreLimpio.isEmpty() || nombreLimpio == null)
            throw new ReglaNegocioException("El nombre no puede estar vacio");
        
        Instrumento i = instrumentoDAO.buscarPorNombre(nombreLimpio);
        
        if(i != null) {
            if(i.getNombre().equalsIgnoreCase(nombreLimpio))
                throw new ReglaNegocioException("Ya existe el instrumento " +  nombreLimpio);
        }
        
        if(!nombreLimpio.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s.-]+$"))
            throw new ReglaNegocioException("El nombre no puede contener numeros o caracteres Especiales");
        
        if(!instrumentoDAO.insertar(new Instrumento(nombreLimpio)))
                throw new ReglaNegocioException("No se pudo registrar el Instrumento.");
    }
}
