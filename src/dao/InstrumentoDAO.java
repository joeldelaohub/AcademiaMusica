/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.Instrumento;

/**
 *
 * @author joeld
 */
public interface InstrumentoDAO {
    ArrayList<Instrumento> listar() throws AccesoDatosException;
    Instrumento buscarPorId(int id) throws AccesoDatosException;
    Instrumento buscarPorNombre(String nombre) throws AccesoDatosException;
    boolean insertar(Instrumento i) throws AccesoDatosException;
    boolean actualizar(Instrumento i) throws AccesoDatosException;
    boolean eliminar(int id)throws AccesoDatosException;
}
