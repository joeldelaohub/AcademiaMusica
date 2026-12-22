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
    ArrayList<Estudiante> listar();
    Estudiante buscarPorId(int id) throws AccesoDatosException;
    Estudiante buscarPorCorreo(String correo);
    boolean insertar(Estudiante u);
    boolean actualizar(Estudiante u);
    boolean eliminar(int id);
    boolean cambiarEstado(EstadoPersona estado, Estudiante e);
    boolean subirNivel(Nivel nivelNuevo, Estudiante e);
}
