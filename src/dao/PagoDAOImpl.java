/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.util.ArrayList;
import modelo.Pago;
import modelo.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import conexion.Conexion;
import java.math.BigDecimal;
import modelo.Nivel;
import java.sql.Types;
import modelo.EstadoPersona;
import modelo.Metodo;
import modelo.Tipo;
import java.time.LocalDateTime;

/**
 *
 * @author joeld
 */
public class PagoDAOImpl implements PagoDAO{
    
    @Override
    public ArrayList<Pago> listar() throws AccesoDatosException{
        ArrayList<Pago> pagos = new ArrayList<>();
        String query = """
                       SELECT e.id AS estudiante_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.id AS pago_id,
                       p.monto AS pago_monto,
                       p.fecha AS pago_fecha,
                       p.metodo AS pago_metodo,
                       p.concepto AS pago_concepto
                       FROM pago p JOIN estudiante e ON p.id_estudiante = e.id
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Estudiante estudiante = new Estudiante(
                            rs.getInt("estudiante_id"),
                            rs.getString("estudiante_nombre"),
                            rs.getString("estudiante_correo"),
                            rs.getString("estudiante_telefono"),
                            rs.getDate("estudiante_fecha_inscripcion").toLocalDate(),
                            Nivel.valueOf(rs.getString("estudiante_nivel")),
                            Tipo.valueOf(rs.getString("estudiante_tipo")),
                            EstadoPersona.valueOf(rs.getString("estudiante_estado"))
                    );

                    pagos.add(new Pago(
                            rs.getInt("pago_id"),
                            estudiante,
                            rs.getBigDecimal("pago_monto"),
                            rs.getObject("pago_fecha", LocalDateTime.class),
                            Metodo.valueOf(rs.getString("pago_metodo")),
                            rs.getString("pago_concepto") == null ? "Sin concepto": rs.getString("pago_concepto")
                    ));
                }
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de pagos. Intentelo mas tarde", ex);
        }
        
        return pagos;
    }
    
    @Override
    public ArrayList<Pago> obtenerPagosEstudiante(int idEstudiante) throws AccesoDatosException {
        ArrayList<Pago> pagos = new ArrayList<>();
        String query = """
                       SELECT e.id AS estudiante_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.id AS pago_id,
                       p.monto AS pago_monto,
                       p.fecha AS pago_fecha,
                       p.metodo AS pago_metodo,
                       p.concepto AS pago_concepto
                       FROM pago p JOIN estudiante e ON p.id_estudiante = e.id
                       WHERE p.id_estudiante = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idEstudiante);
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Estudiante estudiante = new Estudiante(
                            rs.getInt("estudiante_id"),
                            rs.getString("estudiante_nombre"),
                            rs.getString("estudiante_correo"),
                            rs.getString("estudiante_telefono"),
                            rs.getDate("estudiante_fecha_inscripcion").toLocalDate(),
                            Nivel.valueOf(rs.getString("estudiante_nivel")),
                            Tipo.valueOf(rs.getString("estudiante_tipo")),
                            EstadoPersona.valueOf(rs.getString("estudiante_estado"))
                    );

                    pagos.add(new Pago(
                            rs.getInt("pago_id"),
                            estudiante,
                            rs.getBigDecimal("pago_monto"),
                            rs.getObject("pago_fecha", LocalDateTime.class),
                            Metodo.valueOf(rs.getString("pago_metodo")),
                            rs.getString("pago_concepto") == null ? "Sin concepto": rs.getString("pago_concepto")
                    ));
                }
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener los pagos del estudiante", ex);
        }
        
        return pagos;
    }
    
    @Override
    public ArrayList<Pago> obtenerPagosCorreoEstudiante(String correo) throws AccesoDatosException {
        ArrayList<Pago> pagos = new ArrayList<>();
        String query = """
                       SELECT e.id AS estudiante_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.id AS pago_id,
                       p.monto AS pago_monto,
                       p.fecha AS pago_fecha,
                       p.metodo AS pago_metodo,
                       p.concepto AS pago_concepto
                       FROM pago p JOIN estudiante e ON p.id_estudiante = e.id
                       WHERE e.correo = ?
                       ORDER BY p.fecha DESC;
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, correo);
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Estudiante estudiante = new Estudiante(
                            rs.getInt("estudiante_id"),
                            rs.getString("estudiante_nombre"),
                            rs.getString("estudiante_correo"),
                            rs.getString("estudiante_telefono"),
                            rs.getDate("estudiante_fecha_inscripcion").toLocalDate(),
                            Nivel.valueOf(rs.getString("estudiante_nivel")),
                            Tipo.valueOf(rs.getString("estudiante_tipo")),
                            EstadoPersona.valueOf(rs.getString("estudiante_estado"))
                    );

                    pagos.add(new Pago(
                            rs.getInt("pago_id"),
                            estudiante,
                            rs.getBigDecimal("pago_monto"),
                            rs.getObject("pago_fecha", LocalDateTime.class),
                            Metodo.valueOf(rs.getString("pago_metodo")),
                            rs.getString("pago_concepto") == null ? "Sin concepto": rs.getString("pago_concepto")
                    ));
                }
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener los pagos del estudiante", ex);
        }
        
        return pagos;
    }
    
    @Override
    public boolean insertar(Pago p) throws AccesoDatosException {
        String query = "INSERT INTO pago (id_estudiante, monto, fecha, metodo) VALUES (?,?,?,?)";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, p.getEstudiante().getId());
            ps.setBigDecimal(2, p.getMonto());
            ps.setObject(3, p.getFecha());
            ps.setString(4, p.getMetodo().name());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo registrar el pago. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public boolean eliminar(int id) throws AccesoDatosException{
        String query = "DELETE FROM pago WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo eliminar el pago. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public Pago buscarPorId(int id) throws AccesoDatosException {
        String query = """
                       SELECT e.id AS estudiante_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.id AS pago_id,
                       p.monto AS pago_monto,
                       p.fecha AS pago_fecha,
                       p.metodo AS pago_metodo,
                       p.concepto AS pago_concepto
                       FROM pago p JOIN estudiante e ON p.id_estudiante = e.id
                       WHERE p.id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    Estudiante estudiante = new Estudiante(
                        rs.getInt("estudiante_id"),
                        rs.getString("estudiante_nombre"),
                        rs.getString("estudiante_correo"),
                        rs.getString("estudiante_telefono"),
                        rs.getDate("estudiante_fecha_inscripcion").toLocalDate(),
                        Nivel.valueOf(rs.getString("estudiante_nivel")),
                        Tipo.valueOf("estudiante_tipo"),
                        EstadoPersona.valueOf("estudiante_estado")
                    );

                    return new Pago(
                        rs.getInt("pago_id"),
                        estudiante,
                        rs.getBigDecimal("pago_monto"),
                        rs.getObject("pago_fecha", LocalDateTime.class),
                        Metodo.valueOf("pago_metodo"),
                        rs.getString("pago_concepto") == null ? "Sin concepto": rs.getString("pago_concepto")
                    );
                }
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener el pago. Intentelo mas tarde", ex);
        }
        return null;
    }
    
    @Override
    public boolean actualizar(Pago p) throws AccesoDatosException {
        String query = """
                       UPDATE pago SET id_estudiante = ?, monto = ?, fecha = ?, metodo = ?,
                       concepto = ? WHERE id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, p.getEstudiante().getId());
            ps.setBigDecimal(2, p.getMonto());
            ps.setObject(3, p.getFecha());
            ps.setObject(4, p.getMetodo(), Types.OTHER);
            ps.setString(5, p.getConcepto());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo actualizar el pago. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public BigDecimal totalPagado(int idEstudiante) throws AccesoDatosException{
        String query = "SELECT COALESCE(SUM(monto), 0) AS monto_total FROM pago WHERE id_estudiante = ?";
        BigDecimal total = BigDecimal.ZERO;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idEstudiante);
            
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next())
                    total = rs.getBigDecimal("monto_total");
                
                return total;
            }
            
        }catch(SQLException e) {
            // e.printStackTrace();
            throw new AccesoDatosException("No se pudo consultar el total pagado", e);
        }
       
    }
    
    @Override
    public BigDecimal ingresosDelMes() throws AccesoDatosException {
        BigDecimal total = BigDecimal.ZERO;
        String query = """
                SELECT COALESCE(SUM(monto), 0) AS total_pagos
                FROM pago
                WHERE fecha >= DATE_FORMAT(CURDATE(), '%Y-%m-01')                    
                AND fecha <  DATE_ADD(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH);
                """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            try(ResultSet rs = ps.executeQuery()) {
                
                if(rs.next()) {
                    total = rs.getBigDecimal("total_pagos");
                }
                
                return total;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener resultado", ex);
        }
    }
}
