package usc.edu.microfinapp.application;

import usc.edu.microfinapp.domain.balance.BalanceInfo;
import usc.edu.microfinapp.domain.credito.Credito;
import usc.edu.microfinapp.domain.pago.Pago;
import usc.edu.microfinapp.domain.persona.Cliente;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;
import usc.edu.microfinapp.infrastructure.db.CreditoDAO;
import usc.edu.microfinapp.infrastructure.db.PagoDAO;

import java.util.ArrayList;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí centralizo la lógica de negocio relacionada con balances.
Yo quiero tener tanto:
- el balance de un cliente puntual
- como el balance de TODOS los clientes para poder mostrarlo en una tabla en la UI

También meto reglas visuales (sin créditos -> verde, con créditos pero sin pagos -> rojo)
que voy a usar luego en un renderer personalizado.
*/

public class BalanceService {

    private final CreditoDAO creditoDAO;
    private final PagoDAO pagoDAO;
    private final ClienteDAO clienteDAO;

    // Ajuste: ahora recibo también ClienteDAO para poder listar todos los clientes.
    public BalanceService(CreditoDAO creditoDAO, PagoDAO pagoDAO, ClienteDAO clienteDAO) {
        this.creditoDAO = creditoDAO;
        this.pagoDAO = pagoDAO;
        this.clienteDAO = clienteDAO;
    }

    // =========================
    // Lógica para UN cliente
    // =========================

    private double calcularTotalAdeudado(int clienteId) {
        List<Credito> creditos = creditoDAO.listarCreditosPorCliente(clienteId);
        double total = 0.0;
        for (Credito cr : creditos) {
            total += cr.getMontoTotal();
        }
        return total;
    }

    private double calcularTotalPagado(int clienteId) {
        List<Credito> creditos = creditoDAO.listarCreditosPorCliente(clienteId);
        double totalPagado = 0.0;
        for (Credito cr : creditos) {
            List<Pago> pagosCredito = pagoDAO.listarPagosPorCredito(cr.getId());
            for (Pago p : pagosCredito) {
                totalPagado += p.getValorPago();
            }
        }
        return totalPagado;
    }

    // Aquí calculo el balance de un solo cliente.
    public BalanceInfo obtenerBalanceCliente(int clienteId) {
        double adeudado = calcularTotalAdeudado(clienteId);
        double pagado = calcularTotalPagado(clienteId);
        return new BalanceInfo(adeudado, pagado);
    }

    // =========================
    // Lógica para TODOS los clientes (tabla)
    // =========================

    /*
    Aquí construyo la lista de BalanceRow que voy a mostrar en la tabla del formulario BalanceView.
    Por cada cliente saco:
    - total adeudado
    - total pagado
    - saldo
    Y también marco banderas para el color de la fila.
    */
    public List<BalanceRow> obtenerBalanceTodos() {
        List<BalanceRow> resultado = new ArrayList<>();

        // Aquí saco todos los clientes existentes.
        List<Cliente> clientes = clienteDAO.listarClientes();

        for (Cliente c : clientes) {

            double adeudado = calcularTotalAdeudado(c.getId());
            double pagado = calcularTotalPagado(c.getId());

            BalanceRow fila = new BalanceRow(
                    c.getId(),
                    c.getCc(),
                    c.getNombre(),
                    adeudado,
                    pagado
            );

            resultado.add(fila);
        }

        return resultado;
    }
}