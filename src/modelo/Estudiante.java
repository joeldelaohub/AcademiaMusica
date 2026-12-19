/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author joeld
 */
public class Estudiante extends Persona{
    private final LocalDate fechaInscripcion;
    private Nivel nivel;
    private Tipo tipo;
    private EstadoPersona estado;

    public Estudiante(int id, String nombre, String correo,String telefono, LocalDate fechaInscripcion, Nivel nivel, Tipo tipo, EstadoPersona estado) {
        super(id, nombre, correo, telefono);
        this.fechaInscripcion = fechaInscripcion;
        this.nivel = nivel;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Estudiante(String nombre, String correo, String telefono, Nivel nivel, Tipo tipo) {
        super(nombre, correo, telefono);
        this.fechaInscripcion = LocalDate.now();
        this.nivel = nivel;
        this.tipo = tipo;
        this.estado = EstadoPersona.ACTIVO;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public EstadoPersona getEstado() {
        return estado;
    }

    public void setEstado(EstadoPersona estado) {
        this.estado = estado;
    }
}
