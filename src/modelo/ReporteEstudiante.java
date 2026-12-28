package modelo;

import java.math.BigDecimal;

public class ReporteEstudiante {
    private final Estudiante estudiante;
    private final BigDecimal totalPagado;
    private final BigDecimal totalCobrado;
    private final BigDecimal saldoPendiente;

    public ReporteEstudiante(Estudiante estudiante, BigDecimal totalPagado, BigDecimal totalCobrado, BigDecimal saldoPendiente) {
        this.estudiante = estudiante;
        this.totalPagado = totalPagado;
        this.totalCobrado = totalCobrado;
        this.saldoPendiente = saldoPendiente;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public BigDecimal getTotalCobrado() {
        return totalCobrado;
    }

    public BigDecimal getSaldoPendiente() {
        return saldoPendiente;
    }
    
    
}
