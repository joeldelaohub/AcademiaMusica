/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import conexion.Conexion;
import java.util.ArrayList;
import modelo.Profesor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import modelo.EstadoPersona;
/**
 *
 * @author joeld
 */
public class ProfesorDAOImpl implements ProfesorDAO{
    @Override
    public ArrayList<Profesor> listar() {
        ArrayList<Profesor> profesores = new ArrayList<>();
        String query = "SELECT * FROM profesores";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()) {
                profesores.add(new Profesor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getBigDecimal("tarifa_hora"),
                        EstadoPersona.valueOf(rs.getString("estado"))
                ));
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
        
        return profesores;
    }
    
    @Override
    public boolean insertar(Profesor p) {
        String query = """
                       INSERT INTO profesor (nombre, correo, tarifa_hora, estado, telefono)
                       VALUES (?,?,?,?,?)
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCorreo());
            ps.setBigDecimal(3, p.getTarifaHora());
            ps.setObject(4, p.getEstado(), Types.OTHER);
            ps.setString(5, p.getTelefono());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean eliminar(int id) {
        String query = "DELETE FROM profesor WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
                    
        }catch(SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Profesor buscarPorId(int id) {
        String query = "SELECT * FROM profesor WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            ps.setInt(1, id);
            
            if(rs.next()) {
                return new Profesor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getBigDecimal("tarifa_hora"),
                        EstadoPersona.valueOf(rs.getString("estado"))
                );
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public boolean actualizar(Profesor p) {
        String query = """
                       UPDATE profesor SET nombre = ?, correo = ?, tarifa_hora = ?, 
                       estado = ?, telefono = ?
                       WHERE id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCorreo());
            ps.setBigDecimal(3, p.getTarifaHora());
            ps.setObject(4, p.getEstado(), Types.OTHER);
            ps.setString(5, p.getTelefono());
            ps.setInt(6, p.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            
            return false;
        }
    }
}
