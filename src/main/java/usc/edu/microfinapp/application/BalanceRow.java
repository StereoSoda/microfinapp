package usc.edu.microfinapp.application;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo esta clase para representar el resumen financiero de un cliente en una tabla en la interfaz.

Cada fila tiene:
- idCliente, cc, nombre
- totalAdeudado (suma de todos los créditos)
- totalPagado (suma de todos los pagos realizados)
- saldo = adeudado - pagado

También guardo banderas que me sirven para pintar la fila de color en la UI:
- sinCreditos = verde
- conCreditosSinPagos = rojo
*/

public class BalanceRow {

    private final int idCliente;
    private final String cc;
    private final String nombre;
    private final double totalAdeudado;
    private final double totalPagado;
    private final double saldo;

    // Estas banderas me ayudan a saber de qué color pintar la fila.
    private final boolean sinCreditos;
    private final boolean conCreditosSinPagos;

    public BalanceRow(
            int idCliente,
            String cc,
            String nombre,
            double totalAdeudado,
            double totalPagado) {

        this.idCliente = idCliente;
        this.cc = cc;
        this.nombre = nombre;
        this.totalAdeudado = totalAdeudado;
        this.totalPagado = totalPagado;
        this.saldo = totalAdeudado - totalPagado;

        // Aquí determino si el cliente no tiene créditos
        this.sinCreditos = (totalAdeudado == 0.0);

        // Aquí determino si el cliente sí tiene créditos pero no ha hecho pagos
        this.conCreditosSinPagos = (totalAdeudado > 0.0 && totalPagado == 0.0);
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getCc() {
        return cc;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTotalAdeudado() {
        return totalAdeudado;
    }

    public double getTotalPagado() {
        return totalPagado;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean isSinCreditos() {
        return sinCreditos;
    }

    public boolean isConCreditosSinPagos() {
        return conCreditosSinPagos;
    }
}