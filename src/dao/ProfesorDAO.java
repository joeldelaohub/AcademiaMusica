/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.EstadoPersona;
import modelo.Instrumento;
import modelo.Profesor;

/**
 *
 * @author joeld
 */
public interface ProfesorDAO {
    ArrayList<Profesor> listar()throws AccesoDatosException;
    Profesor buscarPorId(int id) throws AccesoDatosException;
    Profesor buscarPorCorreo(String correo)throws AccesoDatosException;
    boolean insertar(Profesor p)throws AccesoDatosException;
    boolean actualizar(Profesor p) throws AccesoDatosException;
    boolean actualizarTarifaHora(BigDecimal nuevoValor, Profesor p)throws AccesoDatosException;
    boolean eliminar(int id)throws AccesoDatosException;
    boolean cambiarEstado(EstadoPersona estado, Profesor p) throws AccesoDatosException;
    boolean asignarInstrumento(Profesor p, Instrumento i)throws AccesoDatosException;
    ArrayList<Instrumento> listarInstrumentosProfesor(int idProfesor) throws AccesoDatosException;
    ArrayList<Profesor> filtrar(String texto)throws AccesoDatosException;
}
