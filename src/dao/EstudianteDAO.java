/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.EstadoPersona;
import modelo.Estudiante;
import modelo.Nivel;

/**
 *
 * @author joeld
 */
public interface EstudianteDAO {
    ArrayList<Estudiante> listar() throws AccesoDatosException;
    Estudiante buscarPorId(int id) throws AccesoDatosException;
    Estudiante buscarPorCorreo(String correo) throws AccesoDatosException;
    boolean insertar(Estudiante u) throws AccesoDatosException;
    boolean actualizar(Estudiante u) throws AccesoDatosException;
    boolean eliminar(int id) throws AccesoDatosException;
    boolean cambiarEstado(EstadoPersona estado, Estudiante e) throws AccesoDatosException;
    boolean subirNivel(Nivel nivelNuevo, Estudiante e) throws AccesoDatosException;
    ArrayList<Estudiante> filtrar(String texto) throws AccesoDatosException;
}
