/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Pago;

/**
 *
 * @author joeld
 */
public interface PagoDAO {
    ArrayList<Pago> listar()throws AccesoDatosException;
    Pago buscarPorId(int id) throws AccesoDatosException;
    boolean insertar(Pago p)throws AccesoDatosException;
    boolean actualizar(Pago p) throws AccesoDatosException;
    boolean eliminar(int id) throws AccesoDatosException;
    BigDecimal totalPagado(int idEstudiante) throws AccesoDatosException;
    ArrayList<Pago> obtenerPagosEstudiante(int idEstudiante) throws AccesoDatosException;
    ArrayList<Pago> obtenerPagosCorreoEstudiante(String correo) throws AccesoDatosException;
    BigDecimal ingresosDelMes() throws AccesoDatosException;
}
