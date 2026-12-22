package servicio;

import dao.AccesoDatosException;
import dao.ClaseDAO;
import dao.EstudianteDAO;
import dao.PagoDAO;
import java.math.BigDecimal;


public class SaldoService {
    private final EstudianteDAO estuDAO;
    private final ClaseDAO claseDAO;
    private final PagoDAO pagoDAO;

    public SaldoService(EstudianteDAO estuDAO, ClaseDAO claseDAO, PagoDAO pagoDAO) {
        this.estuDAO = estuDAO;
        this.claseDAO = claseDAO;
        this.pagoDAO = pagoDAO;
    }
    
    public BigDecimal calcularSaldo(int idEstudiante) throws ReglaNegocioException, AccesoDatosException {
       if(estuDAO.buscarPorId(idEstudiante) == null)
            throw new ReglaNegocioException("El estudiante no existe");
        
        BigDecimal pagado = pagoDAO.totalPagado(idEstudiante);
        BigDecimal cobrado = claseDAO.totalCobrado(idEstudiante);
        
       if(cobrado == null)
          throw new ReglaNegocioException("No se pudo hacer el calculo");
        
        if(pagado == null)
            throw new ReglaNegocioException("No se pudo hacer el calculo");
        
        return cobrado.subtract(pagado);
    }
}
