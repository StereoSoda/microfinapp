package usc.edu.microfinapp.domain.pago;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino el pago. Un pago afecta un crédito específico y tiene un valor y una fecha.
*/

public class Pago {

    private int id;
    private int creditoId;
    private double valorPago;
    private String fechaPago;

    public Pago() {}

    public Pago(int id, int creditoId, double valorPago, String fechaPago) {
        this.id = id;
        this.creditoId = creditoId;
        this.valorPago = valorPago;
        this.fechaPago = fechaPago;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCreditoId() {
        return creditoId;
    }

    public void setCreditoId(int creditoId) {
        this.creditoId = creditoId;
    }

    public double getValorPago() {
        return valorPago;
    }

    public void setValorPago(double valorPago) {
        this.valorPago = valorPago;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    @Override
    public String toString() {
        return "Pago{id=" + id +
                ", creditoId=" + creditoId +
                ", valorPago=" + valorPago +
                ", fechaPago='" + fechaPago + '\'' +
                '}';
    }
}