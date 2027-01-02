package dao;

import java.util.ArrayList;
import modelo.Estudiante;
import modelo.Profesor;
import modelo.Instrumento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import conexion.Conexion;
import java.math.BigDecimal;
import modelo.Nivel;
import java.time.LocalDateTime;
import modelo.EstadoPersona;
import modelo.Tipo;
import modelo.Clase;
import modelo.EstadoClase;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.sql.Time;
/**
 *
 * @author joeld
 */
public class ClaseDAOImpl implements ClaseDAO{
    
    @Override
    public ArrayList<Clase> listar() throws AccesoDatosException{
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                      SELECT 
                       c.id AS clase_id,
                       e.id AS estudiante_id, 
                       p.id AS profesor_id, 
                       i.id AS instrumento_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.nombre AS profesor_nombre, 
                       p.correo AS profesor_correo,
                       p.telefono AS profesor_telefono,
                       p.tarifa_hora AS profesor_tarifa_hora, 
                       p.estado AS profesor_estado,
                       i.nombre AS instrumento_nombre,
                       c.fecha AS clase_fecha, 
                       c.hora_inicio AS clase_hora_inicio, 
                       c.duracion AS clase_duracion, 
                       c.estado AS clase_estado,
                       c.fecha_cancelacion AS clase_fecha_cancelacion,
                       c.monto_cobrado AS clase_monto_cobrado
                       FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                       JOIN profesor p ON c.id_profesor = p.id
                       JOIN instrumento i ON c.id_instrumento = i.id
                       ORDER BY c.id
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {
            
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
                
                Profesor profesor = new Profesor(
                        rs.getInt("profesor_id"),
                        rs.getString("profesor_nombre"),
                        rs.getString("profesor_correo"),
                        rs.getString("profesor_telefono"),
                        rs.getBigDecimal("profesor_tarifa_hora"),
                        EstadoPersona.valueOf(rs.getString("profesor_estado"))
                );
                
                Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                rs.getString("instrumento_nombre"));
                
                clases.add(new Clase(
                        rs.getInt("clase_id"),
                        estudiante,
                        profesor,
                        instrumento,
                        rs.getDate("clase_fecha").toLocalDate(),
                        rs.getTime("clase_hora_inicio").toLocalTime(),
                        rs.getInt("clase_duracion"),
                        EstadoClase.valueOf(rs.getString("clase_estado")),
                        rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                        rs.getBigDecimal("clase_monto_cobrado")
                ));
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clases. Intentelo mas tarde.", ex);
        }
        
        return clases;
    }
    
    @Override
    public ArrayList<Clase> filtrar(String texto) throws AccesoDatosException{
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                      SELECT 
                       c.id AS clase_id,
                       e.id AS estudiante_id, 
                       p.id AS profesor_id, 
                       i.id AS instrumento_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.nombre AS profesor_nombre, 
                       p.correo AS profesor_correo,
                       p.telefono AS profesor_telefono,
                       p.tarifa_hora AS profesor_tarifa_hora, 
                       p.estado AS profesor_estado,
                       i.nombre AS instrumento_nombre,
                       c.fecha AS clase_fecha, 
                       c.hora_inicio AS clase_hora_inicio, 
                       c.duracion AS clase_duracion, 
                       c.estado AS clase_estado,
                       c.fecha_cancelacion AS clase_fecha_cancelacion,
                       c.monto_cobrado AS clase_monto_cobrado
                       FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                       JOIN profesor p ON c.id_profesor = p.id
                       JOIN instrumento i ON c.id_instrumento = i.id
                       WHERE e.nombre LIKE ? OR p.nombre LIKE ? OR i.nombre LIKE ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            ps.setString(3, "%" + texto + "%");
            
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

                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
            }
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clases. Intentelo mas tarde.", ex);
        }
        
        return clases;
    }
    
    @Override
    public Clase buscarPorId(int id) throws AccesoDatosException {
        String query = """
                      SELECT 
                       c.id AS clase_id,
                       e.id AS estudiante_id, 
                       p.id AS profesor_id, 
                       i.id AS instrumento_id, 
                       e.nombre AS estudiante_nombre, 
                       e.correo AS estudiante_correo, 
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       p.nombre AS profesor_nombre, 
                       p.correo AS profesor_correo,
                       p.telefono AS profesor_telefono,
                       p.tarifa_hora AS profesor_tarifa_hora, 
                       p.estado AS profesor_estado,
                       i.nombre AS instrumento_nombre,
                       c.fecha AS clase_fecha, 
                       c.hora_inicio AS clase_hora_inicio, 
                       c.duracion AS clase_duracion, 
                       c.estado AS clase_estado,
                       c.fecha_cancelacion AS clase_fecha_cancelacion,
                       c.monto_cobrado AS clase_monto_cobrado
                       FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                       JOIN profesor p ON c.id_profesor = p.id
                       JOIN instrumento i ON c.id_instrumento = i.id
                       WHERE c.id = ?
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
                            Tipo.valueOf(rs.getString("estudiante_tipo")),
                            EstadoPersona.valueOf(rs.getString("estudiante_estado"))
                    );

                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    return new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                        );
                } // fin del if
                
            } // fin del try interno
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo hacer la busqueda", ex);
        } // fin del catch
        
       return null;
    } // fin del metodo buscarPorId
    
    @Override
    public boolean insertar(Clase c) throws AccesoDatosException {
        String query = """
                       INSERT INTO clase 
                       (id_estudiante, id_profesor, id_instrumento, fecha, hora_inicio, duracion, estado, fecha_cancelacion, monto_cobrado) 
                       VALUES (?,?,?,?,?,?,?,?,?)
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, c.getEstudiante().getId());
            ps.setInt(2, c.getProfesor().getId());
            ps.setInt(3, c.getInstrumento().getId());
            ps.setDate(4, Date.valueOf(c.getFecha()));
            ps.setObject(5, c.getHoraInicio());
            ps.setInt(6, c.getDuracion());
            ps.setString(7, c.getEstado().name());
            ps.setObject(8, c.getFechaCancelacion());
            ps.setBigDecimal(9, c.getMontoCobrado());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo insertar el dato", ex);
        }
    }
    
    @Override
    public boolean eliminar(int id) throws AccesoDatosException {
        String query = "DELETE FROM clase WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo eliminar el dato", ex);
        }
    }
    
    @Override
    public boolean actualizar(Clase c) throws AccesoDatosException {
        String query = """
                       UPDATE clase SET 
                       id_estudiante = ?, id_profesor = ?, id_instrumento = ?, fecha = ?,
                       hora_inicio = ?, duracion = ?, estado = ?, fecha_cancelacion = ?,
                       monto_cobrado = ?
                       WHERE id = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, c.getEstudiante().getId());
            ps.setInt(2, c.getProfesor().getId());
            ps.setInt(3, c.getInstrumento().getId());
            ps.setObject(4, c.getFecha());
            ps.setObject(5, c.getHoraInicio());
            ps.setInt(6, c.getDuracion());
            ps.setString(7, c.getEstado().name());
            ps.setObject(8, c.getFechaCancelacion());
            ps.setBigDecimal(9, c.getMontoCobrado());
            ps.setInt(10, c.getId());
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo actualizar el dato", ex);
        }
    }
    
    @Override
    public BigDecimal totalCobrado(int idEstudiante) throws AccesoDatosException {
        String query = "SELECT COALESCE(SUM(monto_cobrado), 0) AS monto_total FROM clase WHERE id_estudiante = ?";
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
            throw new AccesoDatosException("No se pudo consultar el total cobrado", e);
        }
    }
    
    @Override
    public ArrayList<Clase> listarClasesEstadoEstudiante(int idEstudiante, LocalDate fecha, EstadoClase estado) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_estudiante = ? AND c.fecha = ? AND c.estado = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idEstudiante);
            ps.setDate(2, Date.valueOf(fecha));
            ps.setString(3, estado.name());
            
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
                
                return clases;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clase programadas", ex);
        }
    }
    
    @Override
    public ArrayList<Clase> filtrarClasesEstudiante(int idEstudiante) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_estudiante = ?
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
                
                return clases;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clase programadas", ex);
        }
    }
    
    @Override
    public ArrayList<Clase> listarClasesEstadoProfesor(int idProfesor, LocalDate fecha, EstadoClase estado) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_profesor = ? AND c.fecha = ? AND c.estado = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idProfesor);
            ps.setDate(2, Date.valueOf(fecha));
            ps.setString(3, estado.name());
            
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
                
                return clases;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clases del profesor", ex);
        }
    }
    
    @Override
    public ArrayList<Clase> filtrarClasesFecha(LocalDate fecha) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_profesor = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setDate(1, Date.valueOf(fecha));
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
                
                return clases;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clases del profesor", ex);
        }
    }
    
     @Override
    public ArrayList<Clase> filtrarClasesProfesor(int idProfesor) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_profesor = ?
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idProfesor);
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                }
                
                return clases;
            }
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener la lista de clases del profesor", ex);
        }
    }
    
    @Override
    public boolean cancelarClase(int idClase, EstadoClase estado, BigDecimal montoCobrado) throws AccesoDatosException {
        String query = "UPDATE clase SET estado = ?, monto_cobrado = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, estado.name());
            ps.setBigDecimal(2, montoCobrado);
            ps.setInt(3, idClase);
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No fue posible cancelar la clase", ex);
        }
    }
    
    @Override
    public boolean marcarRealizadaClase(int idClase, EstadoClase estado, BigDecimal montoCobrado) throws AccesoDatosException {
        String query = "UPDATE clase SET estado = ?, monto_cobrado = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, estado.name());
            ps.setBigDecimal(2, montoCobrado);
            ps.setInt(3, idClase);
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No fue posible cambiar el estado de la clase", ex);
        }
    }
    
    @Override
    public boolean reprogramarClase(int idClase,LocalDate fecha, EstadoClase estado, LocalTime hora) throws AccesoDatosException {
        String query = "UPDATE clase SET fecha = ?, estado = ?, hora_inicio = ? WHERE id = ?";
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setDate(1, Date.valueOf(fecha));
            ps.setString(2, estado.name());
            ps.setTime(3, Time.valueOf(hora));
            ps.setInt(4, idClase);
            
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo reprogramar la clase", ex);
        }
    }
    
    @Override
    public ArrayList<Clase> listarClasesRangoFechaProfesor(int idProfesor, LocalDate fecha1, LocalDate fecha2) throws AccesoDatosException {
        ArrayList<Clase> clases = new ArrayList<>();
        String query = """
                       SELECT 
                        c.id AS clase_id,
                        e.id AS estudiante_id, 
                        p.id AS profesor_id, 
                        i.id AS instrumento_id, 
                        e.nombre AS estudiante_nombre, 
                        e.correo AS estudiante_correo, 
                        e.telefono AS estudiante_telefono,
                        e.fecha_inscripcion AS estudiante_fecha_inscripcion,
                        e.nivel AS estudiante_nivel,
                        e.tipo AS estudiante_tipo,
                        e.estado AS estudiante_estado,
                        p.nombre AS profesor_nombre, 
                        p.correo AS profesor_correo,
                        p.telefono AS profesor_telefono,
                        p.tarifa_hora AS profesor_tarifa_hora, 
                        p.estado AS profesor_estado,
                        i.nombre AS instrumento_nombre,
                        c.fecha AS clase_fecha, 
                        c.hora_inicio AS clase_hora_inicio, 
                        c.duracion AS clase_duracion, 
                        c.estado AS clase_estado,
                        c.fecha_cancelacion AS clase_fecha_cancelacion,
                        c.monto_cobrado AS clase_monto_cobrado
                        FROM clase c JOIN estudiante e ON c.id_estudiante = e.id 
                        JOIN profesor p ON c.id_profesor = p.id
                        JOIN instrumento i ON c.id_instrumento = i.id
                        WHERE c.id_profesor = ? AND c.fecha BETWEEN ? AND ?
                       """;
        
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, idProfesor);
            ps.setDate(2, Date.valueOf(fecha1));
            ps.setDate(2, Date.valueOf(fecha2));
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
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
                
                    Profesor profesor = new Profesor(
                            rs.getInt("profesor_id"),
                            rs.getString("profesor_nombre"),
                            rs.getString("profesor_correo"),
                            rs.getString("profesor_telefono"),
                            rs.getBigDecimal("profesor_tarifa_hora"),
                            EstadoPersona.valueOf(rs.getString("profesor_estado"))
                    );

                    Instrumento instrumento = new Instrumento(rs.getInt("instrumento_id"),
                                    rs.getString("instrumento_nombre"));

                    clases.add(new Clase(
                            rs.getInt("clase_id"),
                            estudiante,
                            profesor,
                            instrumento,
                            rs.getDate("clase_fecha").toLocalDate(),
                            rs.getTime("clase_hora_inicio").toLocalTime(),
                            rs.getInt("clase_duracion"),
                            EstadoClase.valueOf(rs.getString("clase_estado")),
                            rs.getObject("clase_fecha_cancelacion", LocalDateTime.class),
                            rs.getBigDecimal("clase_monto_cobrado")
                    ));
                    
                } // fin del while
                
                return clases;
            } // fin del try interno
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo obtener resultados.", ex);
        } // fin del catch
    }
}
