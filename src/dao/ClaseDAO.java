/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import modelo.Clase;

/**
 *
 * @author joeld
 */
public interface ClaseDAO {
    ArrayList<Clase> listar()throws AccesoDatosException;
    Clase buscarPorId(int id)throws AccesoDatosException;
    boolean insertar(Clase c) throws AccesoDatosException;
    boolean actualizar(Clase c) throws AccesoDatosException;
    boolean eliminar(int id) throws AccesoDatosException;
    BigDecimal totalCobrado(int idEstudiante) throws AccesoDatosException;
    ArrayList<Clase> listarClasesProgramadasEstudiante(int idEstudiante, LocalDate fecha) throws AccesoDatosException;
    ArrayList<Clase> listarClasesProgramadasProfesor(int idProfesor, LocalDate fecha) throws AccesoDatosException;
}
