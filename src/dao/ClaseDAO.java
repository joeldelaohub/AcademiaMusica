/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Clase;

/**
 *
 * @author joeld
 */
public interface ClaseDAO {
    ArrayList<Clase> listar();
    Clase buscarPorId(int id);
    boolean insertar(Clase c);
    boolean actualizar(Clase c);
    boolean eliminar(int id);
    BigDecimal totalCobrado(int idEstudiante) throws AccesoDatosException;
}
