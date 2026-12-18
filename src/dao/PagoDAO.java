/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.ArrayList;
import modelo.Pago;

/**
 *
 * @author joeld
 */
public interface PagoDAO {
    ArrayList<Pago> listar();
    Pago buscarPorId(int id);
    boolean insertar(Pago p);
    boolean actualizar(Pago p);
    boolean eliminar(int id);
}
