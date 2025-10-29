package usc.edu.microfinapp.domain.credito;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino el crédito. Un crédito está asociado a un cliente (clienteId),
tiene un monto total prestado y una fecha de creación.
*/

public class Credito {

    private int id;
    private int clienteId;
    private double montoTotal;
    private String fechaCreacion;

    public Credito() {}

    public Credito(int id, int clienteId, double montoTotal, String fechaCreacion) {
        this.id = id;
        this.clienteId = clienteId;
        this.montoTotal = montoTotal;
        this.fechaCreacion = fechaCreacion;
    }

    // Aquí retorno el id del crédito.
    public int getId() {
        return id;
    }

    // Aquí seteo el id cuando SQLite me lo genera.
    public void setId(int id) {
        this.id = id;
    }

    // Aquí retorno el id del cliente dueño.
    public int getClienteId() {
        return clienteId;
    }

    // Aquí actualizo el cliente dueño.
    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    // Aquí retorno el monto total prestado.
    public double getMontoTotal() {
        return montoTotal;
    }

    // Aquí permito ajustar el monto si se requiere.
    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    // Aquí retorno la fecha de creación.
    public String getFechaCreacion() {
        return fechaCreacion;
    }

    // Aquí actualizo la fecha de creación.
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    // Aquí hago legible el objeto.
    @Override
    public String toString() {
        return "Credito{id=" + id +
                ", clienteId=" + clienteId +
                ", montoTotal=" + montoTotal +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                '}';
    }
}