/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.Instrumento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import conexion.Conexion;

/**
 *
 * @author joeld
 */
public class InstrumentoDAOImpl implements InstrumentoDAO{
    
    @Override
    public ArrayList<Instrumento> listar() {
        ArrayList<Instrumento> instrumentos = new ArrayList<>();
        String query = "SELECT * FROM instrumento";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
            while(rs.next()) {
                instrumentos.add(new Instrumento(
                        rs.getInt("id"),
                        rs.getString("nombre")
                ));
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
        
        return instrumentos;
    }
    
    @Override
    public boolean insertar(Instrumento i) {
        String query = "INSERT INTO instrumento (nombre) VALUES (?)";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, i.getNombre());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            
            return false;
        }
    }
    
    @Override
    public boolean eliminar(int id) {
        String query = "DELETE FROM instrumento WHERE id = ?";
        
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
    public Instrumento buscarPorId(int id) {
        String query = "SELECT * FROM instrumento WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return new Instrumento(rs.getInt("id"), rs.getString("nombre"));
                }
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public Instrumento buscarPorNombre(String nombre) {
        String query = "SELECT * FROM instrumento WHERE nombre = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, nombre);
            
            try(ResultSet rs = ps.executeQuery()) {
                
                if(rs.next()) {
                    return new Instrumento(rs.getInt("id"), rs.getString("nombre"));
                }
                
            }catch(SQLException ex) {
                ex.printStackTrace();
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
        }
        
        return null;
    }
    
    @Override
    public boolean actualizar(Instrumento i) {
        String query = "UPDATE instrumento SET nombre = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, i.getNombre());
            ps.setInt(2, i.getId());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
