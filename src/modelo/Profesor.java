/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;

/**
 *
 * @author joeld
 */
public class Profesor extends Persona{
    private BigDecimal tarifaHora;
    private EstadoPersona estado;

    public Profesor(int id, String nombre, String correo, BigDecimal tarifaHora, EstadoPersona estado) {
        super(id, nombre, correo);
        this.tarifaHora = tarifaHora;
        this.estado = estado;
    }

    public Profesor( String nombre, String correo, BigDecimal tarifaHora, EstadoPersona estado) {
        super(nombre, correo);
        this.tarifaHora = tarifaHora;
        this.estado = estado;
    }

    public BigDecimal getTarifaHora() {
        return tarifaHora;
    }

    public void setTarifaHora(BigDecimal tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public EstadoPersona getEstado() {
        return estado;
    }

    public void setEstado(EstadoPersona estado) {
        this.estado = estado;
    }
    
    
}
