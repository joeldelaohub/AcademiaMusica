/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 *
 * @author joeld
 */
public class Clase {
    private int id;
    private Estudiante estudiante;
    private Profesor profesor;
    private Instrumento instrumento;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    private EstadoClase estado;
    private LocalDateTime fechaCancelacion;
    private BigDecimal montoCobrado;

    public Clase(int id, Estudiante estudiante, Profesor profesor, Instrumento instrumento, 
            LocalDate fecha, LocalTime horaInicio, int duracion, EstadoClase estado,
            LocalDateTime fechaCancelacion, BigDecimal montoCobrado) {
        this.id = id;
        this.estudiante = estudiante;
        this.profesor = profesor;
        this.instrumento = instrumento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.estado = estado;
        this.fechaCancelacion = fechaCancelacion;
        this.montoCobrado = montoCobrado;
    }

    public Clase(Estudiante estudiante, Profesor profesor, Instrumento instrumento, 
            LocalDate fecha, LocalTime horaInicio, int duracion, EstadoClase estado,
            LocalDateTime fechaCancelacion, BigDecimal montoCobrado) {
        this.estudiante = estudiante;
        this.profesor = profesor;
        this.instrumento = instrumento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        this.estado = estado;
        this.fechaCancelacion = fechaCancelacion;
        this.montoCobrado = montoCobrado;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public EstadoClase getEstado() {
        return estado;
    }

    public void setEstado(EstadoClase estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(LocalDateTime fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public BigDecimal getMontoCobrado() {
        return montoCobrado;
    }

    public void setMontoCobrado(BigDecimal montoCobrado) {
        this.montoCobrado = montoCobrado;
    }
    
    
}
