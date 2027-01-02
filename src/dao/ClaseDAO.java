/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import modelo.Clase;
import modelo.EstadoClase;

/**
 *
 * @author joeld
 */
public interface ClaseDAO {
    ArrayList<Clase> listar()throws AccesoDatosException;
    ArrayList<Clase> filtrar(String texto)throws AccesoDatosException;
    ArrayList<Clase> listarClasesEstadoEstudiante(int idEstudiante, LocalDate fecha, EstadoClase estado) throws AccesoDatosException;
    ArrayList<Clase> listarClasesEstadoProfesor(int idProfesor, LocalDate fecha, EstadoClase estado) throws AccesoDatosException;
    ArrayList<Clase> listarClasesRangoFechaProfesor(int idProfesor, LocalDate fecha1, LocalDate fecha2) throws AccesoDatosException;
    ArrayList<Clase> filtrarClasesProfesor(int idProfesor) throws AccesoDatosException;
    ArrayList<Clase> filtrarClasesFecha(LocalDate fecha) throws AccesoDatosException;
    ArrayList<Clase> filtrarClasesEstudiante(int idEstudiante) throws AccesoDatosException;
    Clase buscarPorId(int id)throws AccesoDatosException;
    boolean insertar(Clase c) throws AccesoDatosException;
    boolean actualizar(Clase c) throws AccesoDatosException;
    boolean eliminar(int id) throws AccesoDatosException;
    BigDecimal totalCobrado(int idEstudiante) throws AccesoDatosException;
    boolean cancelarClase(int idClase, EstadoClase estado, BigDecimal montoCobrado) throws AccesoDatosException;
    boolean marcarRealizadaClase(int idClase, EstadoClase estado, BigDecimal montoCobrado) throws AccesoDatosException;
    boolean reprogramarClase(int idClase, LocalDate fecha, EstadoClase estado, LocalTime hora) throws AccesoDatosException;
}
