/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import java.util.ArrayList;
import modelo.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Types;
import modelo.EstadoPersona;
import modelo.Nivel;
import modelo.Tipo;
/**
 *
 * @author joeld
 */
public class EstudianteDAOImpl implements EstudianteDAO{
    
    @Override
    public ArrayList<Estudiante> listar() throws AccesoDatosException{
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        String query = "SELECT * FROM estudiante";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()) {
                estudiantes.add(new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_inscripcion").toLocalDate(), 
                        Nivel.valueOf(rs.getString("nivel")),
                        Tipo.valueOf(rs.getString("tipo")),
                        EstadoPersona.valueOf( rs.getString("estado"))
                        )
                );
            }
            
        }catch(SQLException e) {
            e.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de los Estudiantes. Intentelo mas tarde", e);
        }
        
        return estudiantes;
    }
    
    @Override
    public boolean insertar(Estudiante e) throws AccesoDatosException {
        String query = """ 
                       INSERT INTO estudiante (nombre, telefono, correo, fecha_inscripcion, nivel, tipo, estado) 
                       VALUES (?, ?, ?, ?, ?, ?, ?)
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getTelefono());
            ps.setString(3, e.getCorreo());
            ps.setDate(4, Date.valueOf(e.getFechaInscripcion()));
            ps.setString(5, e.getNivel().name());
            ps.setString(6, e.getTipo().name());
            ps.setString(7, e.getEstado().name());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo registrar al estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public boolean eliminar(int id) throws AccesoDatosException {
        String query = "DELETE FROM estudiante WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo eliminar al estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public Estudiante buscarPorId(int id) throws AccesoDatosException {
        Estudiante e = null;
        String query = "SELECT * FROM estudiante WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next())
                    e = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getDate("fecha_inscripcion").toLocalDate(), 
                        Nivel.valueOf(rs.getString("nivel")),
                        Tipo.valueOf(rs.getString("tipo")),
                        EstadoPersona.valueOf( rs.getString("estado"))
                    );
                    
                return e;
            }
            
        }catch(SQLException ex) {
            // ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener el Estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public Estudiante buscarPorCorreo(String correo) throws AccesoDatosException {
        String query = "SELECT * FROM estudiante WHERE correo = ?";
        Estudiante estudiante = null;
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, correo);
            
            try(ResultSet rs = ps.executeQuery()) {
            
                if(rs.next()) {
                    estudiante = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getDate("fecha_inscripcion").toLocalDate(), 
                        Nivel.valueOf(rs.getString("nivel")),
                        Tipo.valueOf(rs.getString("tipo")),
                        EstadoPersona.valueOf( rs.getString("estado"))
                    );
                }
                
                return estudiante;
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener el Estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public boolean actualizar(Estudiante e) throws AccesoDatosException{
        String query = """
                       UPDATE estudiante SET nombre = ?, telefono = ?, correo = ?,
                       fecha_inscripcion = ?, nivel = ?, tipo = ?, estado = ?
                       WHERE id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getTelefono());
            ps.setString(3, e.getCorreo());
            ps.setDate(4, Date.valueOf(e.getFechaInscripcion()));
            ps.setString(5, e.getNivel().name());
            ps.setString(6, e.getTipo().name());
            ps.setString(7, e.getEstado().name());
            ps.setInt(8, e.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo acutalizar al Estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public boolean cambiarEstado(EstadoPersona estado, Estudiante e) throws AccesoDatosException{
        String query = "UPDATE estudiante SET estado = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, estado.name());
            ps.setInt(2, e.getId());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo cambiar el estado de un Estudiante. Intentelo mas tarde", ex);
        }
    }
    
    @Override
    public boolean subirNivel(Nivel nivelNuevo, Estudiante e) throws AccesoDatosException {
        String query = "UPDATE estudiante SET nivel = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, nivelNuevo.name());
            ps.setInt(2, e.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo subir de nivel al Estudiante. Intentelo mas tarde", ex);
        }
    }
    
     @Override
    public ArrayList<Estudiante> filtrar(String texto) throws AccesoDatosException{
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        String query = "SELECT * FROM estudiante WHERE correo LIKE ? OR nombre LIKE ? OR telefono LIKE ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setString(3, "%" + texto + "%");
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    estudiantes.add(new Estudiante(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("telefono"),
                            rs.getDate("fecha_inscripcion").toLocalDate(), 
                            Nivel.valueOf(rs.getString("nivel")),
                            Tipo.valueOf(rs.getString("tipo")),
                            EstadoPersona.valueOf( rs.getString("estado"))
                            )
                    );
                }
            }
            
        }catch(SQLException e) {
            e.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de los Estudiantes. Intentelo mas tarde", e);
        }
        
        return estudiantes;
    }
}
