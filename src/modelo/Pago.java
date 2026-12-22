/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @author joeld
 */
public class Pago {
    private int id;
    private final Estudiante estudiante;    
    private final BigDecimal monto;
    private final LocalDateTime fecha;
    private final Metodo metodo;
    private String concepto;

    public Pago(int id, Estudiante estudiante, BigDecimal monto, LocalDateTime fecha, Metodo metodo, String concepto) {
        this.id = id;
        this.estudiante = estudiante;
        this.monto = monto;
        this.fecha = fecha;
        this.metodo = metodo;
        this.concepto = concepto;
    }

    public Pago(Estudiante estudiante, BigDecimal monto, Metodo metodo, String concepto) {
        this.estudiante = estudiante;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
        this.metodo = metodo;
        this.concepto = concepto;
    }
    
    public Pago(Estudiante estudiante, BigDecimal monto, Metodo metodo) {
        this.estudiante = estudiante;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
        this.metodo = metodo;
    }
    
    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Metodo getMetodo() {
        return metodo;
    }

    public String getConcepto() {
        return concepto;
    }
    
    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }
}
