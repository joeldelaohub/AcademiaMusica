/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.Profesor;

/**
 *
 * @author joeld
 */
public interface ProfesorDAO {
    ArrayList<Profesor> listar();
    Profesor buscarPorId(int id);
    boolean insertar(Profesor p);
    boolean actualizar(Profesor p);
    boolean eliminar(int id);
}
