/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.EstadoPersona;
import modelo.Instrumento;
import modelo.Profesor;

/**
 *
 * @author joeld
 */
public interface ProfesorDAO {
    ArrayList<Profesor> listar();
    Profesor buscarPorId(int id);
    Profesor buscarPorCorreo(String correo);
    boolean insertar(Profesor p);
    boolean actualizar(Profesor p);
    boolean actualizarTarifaHora(BigDecimal nuevoValor, Profesor p);
    boolean eliminar(int id);
    boolean cambiarEstado(EstadoPersona estado, Profesor p);
    boolean asignarInstrumento(Profesor p, Instrumento i);
    ArrayList<Instrumento> listarInstrumentosProfesor(Profesor p);
}
