/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.Instrumento;

/**
 *
 * @author joeld
 */
public interface InstrumentoDAO {
    ArrayList<Instrumento> listar();
    Instrumento buscarPorId(int id);
    Instrumento buscarPorNombre(String nombre);
    boolean insertar(Instrumento i);
    boolean actualizar(Instrumento i);
    boolean eliminar(int id);
}
