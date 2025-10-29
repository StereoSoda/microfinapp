package usc.edu.microfinapp.domain.balance;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo un objeto sencillo para representar el resumen financiero de un cliente.
Este objeto es lo que yo quiero mostrar luego en la interfaz (Swing).
*/

public class BalanceInfo {

    private final double totalAdeudado;
    private final double totalPagado;
    private final double saldo;

    // Aquí calculo el saldo automáticamente como adeudado - pagado.
    public BalanceInfo(double totalAdeudado, double totalPagado) {
        this.totalAdeudado = totalAdeudado;
        this.totalPagado = totalPagado;
        this.saldo = totalAdeudado - totalPagado;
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

    @Override
    public String toString() {
        return "BalanceInfo{adeudado=" + totalAdeudado +
                ", pagado=" + totalPagado +
                ", saldo=" + saldo + '}';
    }
}