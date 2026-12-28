package servicio;

import dao.AccesoDatosException;
import dao.ClaseDAO;
import dao.PagoDAO;
import dao.ProfesorDAO;
import dao.ReporteDAO;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import modelo.Clase;
import modelo.Profesor;
import modelo.ReporteEstudiante;

public class ReporteService {
    private final ClaseDAO clasDAO;
    private final ProfesorDAO profeDAO;
    private final ReporteDAO reporDAO;
    private final PagoDAO pagoDAO;

    public ReporteService(ClaseDAO clasDAO, ProfesorDAO profeDAO, ReporteDAO reporDAO, PagoDAO pagoDAO) {
        this.clasDAO = clasDAO;
        this.profeDAO = profeDAO;
        this.reporDAO = reporDAO;
        this.pagoDAO = pagoDAO;
    }
    
    public ArrayList<Clase> clasesProfesorRangoFechas(int idProfesor, LocalDate fecha1, LocalDate fecha2) throws AccesoDatosException, ReglaNegocioException {
        Profesor encontrado = profeDAO.buscarPorId(idProfesor);
        
        if(encontrado == null)
            throw new ReglaNegocioException("No se encontro el profesor");
        
        return clasDAO.listarClasesRangoFechaProfesor(idProfesor, fecha1, fecha2);
    }
    
    public ArrayList<ReporteEstudiante> estudiantesSaldoPendiente() throws AccesoDatosException {
        return reporDAO.listarEstudianteConSaldoPendiente();
    }
    
    public BigDecimal obtenerIngresosDelMes() throws AccesoDatosException, ReglaNegocioException {
        return pagoDAO.ingresosDelMes();
    }
}
