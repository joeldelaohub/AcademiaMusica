/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import conexion.Conexion;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Profesor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.EstadoPersona;
import modelo.Instrumento;
/**
 *
 * @author joeld
 */
public class ProfesorDAOImpl implements ProfesorDAO{
    @Override
    public ArrayList<Profesor> listar() throws AccesoDatosException{
        ArrayList<Profesor> profesores = new ArrayList<>();
        String query = "SELECT * FROM profesor";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)){
            
            try( ResultSet rs = ps.executeQuery()) {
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
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de profesores", ex);
        }
        
        return profesores;
    }
    
    @Override
    public ArrayList<Profesor> filtrar(String texto) throws AccesoDatosException{
        ArrayList<Profesor> profesores = new ArrayList<>();
        String query = "SELECT * FROM profesor WHERE correo LIKE ? OR nombre LIKE ? OR telefono LIKE ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)){
            
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setString(3, "%" + texto + "%");
            
            try( ResultSet rs = ps.executeQuery()) {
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
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de profesores", ex);
        }
        
        return profesores;
    }
    
    @Override
    public boolean insertar(Profesor p) throws AccesoDatosException{
        String query = """
                       INSERT INTO profesor (nombre, correo, tarifa_hora, estado, telefono)
                       VALUES (?,?,?,?,?)
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCorreo());
            ps.setBigDecimal(3, p.getTarifaHora());
            ps.setString(4, p.getEstado().name());
            ps.setString(5, p.getTelefono());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo registrar al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public boolean eliminar(int id) throws AccesoDatosException{
        String query = "DELETE FROM profesor WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
                    
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo eliminar al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public Profesor buscarPorId(int id) throws AccesoDatosException {
        String query = "SELECT * FROM profesor WHERE id = ?";
        Profesor p = null;
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            try(ResultSet rs = ps.executeQuery()) {
            
                if(rs.next())
                    p = new Profesor(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("telefono"),
                            rs.getBigDecimal("tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("estado"))
                    );
                
                return p;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public Profesor buscarPorCorreo(String correo) throws AccesoDatosException {
        String query = "SELECT * FROM profesor WHERE correo = ?";
        Profesor p = null;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, correo);
            
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) 
                    p = new Profesor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getBigDecimal("tarifa_hora"),
                        EstadoPersona.valueOf(rs.getString("estado"))
                    );
                
                return p;
            }
            
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public boolean actualizar(Profesor p) throws AccesoDatosException {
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
            ps.setString(4, p.getEstado().name());
            ps.setString(5, p.getTelefono());
            ps.setInt(6, p.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo actualizar al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public boolean actualizarTarifaHora(BigDecimal nuevaTarfia, Profesor p) throws AccesoDatosException {
        String query = """
                       UPDATE profesor SET tarifa_hora = ? WHERE id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setBigDecimal(1, nuevaTarfia);
            ps.setInt(2, p.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo actualizar la tarifa al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public boolean asignarInstrumento(Profesor p, Instrumento i) throws AccesoDatosException {
        String query = "INSERT INTO instrumento_profesor (id_instrumento, id_profesor) VALUES (?,?)";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, i.getId());
            ps.setInt(2, p.getId());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException e) {
            e.printStackTrace();
           throw new AccesoDatosException("No se pudo asignar instrumento al profesor. Intentelo mas tarde.", e);
        }
    }
    
    @Override
    public boolean cambiarEstado(EstadoPersona estado, Profesor p) throws AccesoDatosException {
        String query = "UPDATE profesor SET estado = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, estado.name());
            ps.setInt(2, p.getId());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo cambiar de estado al profesor. Intentelo mas tarde.", ex);
        }
    }
    
    @Override
    public ArrayList<Instrumento> listarInstrumentosProfesor(int idProfesor) throws AccesoDatosException {
         ArrayList<Instrumento> instrumentos = new ArrayList<>();
        String query = """
                       SELECT ip.id_instrumento AS instrumento_id, i.nombre AS instrumento_nombre
                       FROM instrumento_profesor ip JOIN instrumento i 
                       ON ip.id_instrumento = i.id
                       WHERE id_profesor = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idProfesor);
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    instrumentos.add(new Instrumento(rs.getInt("instrumento_id"), rs.getString("instrumento_nombre")
                    ));
                }
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de instrumentos del profesor. Intentelo mas tarde.", ex);
        }
        
        return instrumentos;
    }
}
