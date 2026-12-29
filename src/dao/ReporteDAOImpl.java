package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import conexion.Conexion;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.EstadoPersona;
import modelo.Estudiante;
import modelo.Nivel;
import modelo.ReporteEstudiante;
import modelo.Tipo;

public class ReporteDAOImpl implements ReporteDAO{
    
    @Override
    public ArrayList<ReporteEstudiante> listarEstudianteConSaldoPendiente() throws AccesoDatosException {
        ArrayList<ReporteEstudiante> reporte = new ArrayList<>();
        String query = """
                       SELECT e.id AS estudiante_id,
                       e.nombre AS estudiante_nombre,
                       e.correo AS estudiante_correo,
                       e.telefono AS estudiante_telefono,
                       e.fecha_inscripcion AS estudiante_fechaInscripcion,
                       e.nivel AS estudiante_nivel,
                       e.tipo AS estudiante_tipo,
                       e.estado AS estudiante_estado,
                       COALESCE(p.total_pagado, 0) AS total_pagado, 
                       COALESCE(c.total_cobrado, 0) AS total_cobrado, 
                       COALESCE((c.total_cobrado - p.total_pagado), 0) AS saldo_pendiente
                       FROM estudiante e
                       LEFT JOIN 
                       (
                       	SELECT id_estudiante, SUM(monto) AS total_pagado
                       	FROM pago
                       	group by id_estudiante
                       ) AS p
                       ON e.id = p.id_estudiante
                       LEFT JOIN
                       (	
                       	SELECT id_estudiante, SUM(monto_cobrado) AS total_cobrado
                       	FROM clase
                       	GROUP BY id_estudiante
                       ) AS c
                       ON e.id = c.id_estudiante
                       WHERE (c.total_cobrado - p.total_pagado) > 0
                       ORDER BY (c.total_cobrado - p.total_pagado) DESC;
                       """;
        
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(query)) {
            
            try(ResultSet rs = ps.executeQuery()) {
                
                while(rs.next()) {
                    Estudiante e = new Estudiante(
                        rs.getInt("estudiante_id"),
                        rs.getString("estudiante_nombre"),
                        rs.getString("estudiante_correo"),
                        rs.getString("estudiante_telefono"),
                        rs.getDate("estudiante_fechaInscripcion").toLocalDate(),
                        Nivel.valueOf(rs.getString("estudiante_nivel")),
                        Tipo.valueOf(rs.getString("estudiante_tipo")),
                        EstadoPersona.valueOf(rs.getString("estudiante_estado"))
                    );
                    
                    reporte.add(new ReporteEstudiante(
                            e,
                            rs.getBigDecimal("total_pagado"),
                            rs.getBigDecimal("total_cobrado"),
                            rs.getBigDecimal("saldo_pendiente")
                    )); 
                } // fin del While
                
                return reporte;
            } // fin del try interno
            
        }catch(SQLException ex) {
            ex.printStackTrace();
            throw new AccesoDatosException("No se pudo realizar el reporte.", ex);
        }
    }
}
