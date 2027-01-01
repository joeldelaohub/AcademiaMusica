package vista;

import dao.ClaseDAO;
import dao.ClaseDAOImpl;
import dao.EstudianteDAO;
import dao.EstudianteDAOImpl;
import dao.InstrumentoDAO;
import dao.InstrumentoDAOImpl;
import dao.PagoDAO;
import dao.PagoDAOImpl;
import dao.ProfesorDAO;
import dao.ProfesorDAOImpl;
import servicio.ClaseService;
import servicio.EstudianteService;
import servicio.InstrumentoService;
import servicio.PagoService;
import servicio.ProfesorService;
import servicio.SaldoService;

public class Main {
    public static void main(String[] args) {
        Navegador navegador = new  Navegador();
        // Interfaces
        EstudianteDAO estuDAO = new EstudianteDAOImpl();
        ProfesorDAO profesorDAO = new ProfesorDAOImpl();
        InstrumentoDAO instrumentoDAO = new InstrumentoDAOImpl();
        ClaseDAO claseDAO = new ClaseDAOImpl();
        PagoDAO pagoDAO = new PagoDAOImpl();
        //Services
        EstudianteService estuService = new EstudianteService(estuDAO);
        ProfesorService profeService = new ProfesorService(profesorDAO, instrumentoDAO);
        SaldoService salService = new SaldoService(estuDAO, claseDAO, pagoDAO);
        ClaseService claseService = new ClaseService(claseDAO, estuDAO, profesorDAO, instrumentoDAO, salService);
        PagoService pagoService = new PagoService(pagoDAO, estuDAO);
        InstrumentoService instrumentoService = new InstrumentoService(instrumentoDAO);
        
        PantallaPrincipal pantalla = new PantallaPrincipal(navegador, estuService, profeService, claseService, pagoService, salService, instrumentoService);
        pantalla.setLocationRelativeTo(null);
        pantalla.setVisible(true);
    }
}
