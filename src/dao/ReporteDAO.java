package dao;

import java.util.ArrayList;
import modelo.ReporteEstudiante;

/**
 *
 * @author joeld
 */
public interface ReporteDAO {
    ArrayList<ReporteEstudiante> listarEstudianteConSaldoPendiente() throws AccesoDatosException;
}
