package usc.edu.microfinapp.ui.swing;

import usc.edu.microfinapp.domain.credito.Credito;
import usc.edu.microfinapp.domain.pago.Pago;
import usc.edu.microfinapp.domain.persona.Cliente;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;
import usc.edu.microfinapp.infrastructure.db.CreditoDAO;
import usc.edu.microfinapp.infrastructure.db.PagoDAO;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo la ventana interna para registrar pagos.
Yo hago este formulario para que el usuario no tenga que escribir IDs manualmente
ni la fecha del pago. En su lugar:

- Muestro un combo con los créditos existentes. Cada opción del combo se muestra
  como "NOMBRECLIENTE - $MONTOCREDITO", pero por dentro yo conservo el id real del crédito.
- El monto del pago se digita normalmente en un JTextField editable.
- La fecha del pago la pongo automáticamente con LocalDate.now() cuando guardo,
  así el usuario no tiene que escribir "YYYY-MM-DD".
*/

public class PagoForm extends JInternalFrame {

    // Aquí guardo las dependencias para hablar con la base de datos.
    private final PagoDAO pagoDAO;
    private final CreditoDAO creditoDAO;
    private final ClienteDAO clienteDAO;

    // Componentes gráficos
    private JComboBox<CreditoOpcion> comboCredito;
    private JTextField txtValor;

    // Aquí creo el formulario de pagos. Recibo todos los DAO necesarios.
    public PagoForm(PagoDAO pagoDAO, CreditoDAO creditoDAO, ClienteDAO clienteDAO) {
        super("Registrar Pago", true, true, true, true);
        this.pagoDAO = pagoDAO;
        this.creditoDAO = creditoDAO;
        this.clienteDAO = clienteDAO;

        initComponents();

        setSize(500, 240);
        setVisible(true);

        // Aquí hago que el cursor arranque en el campo de valor pago.
        SwingUtilities.invokeLater(() -> txtValor.requestFocusInWindow());
    }

    // Aquí creo todos los controles de la interfaz visual.
    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblCredito = new JLabel("Crédito:");
        JLabel lblValor = new JLabel("Valor del Pago:");

        comboCredito = new JComboBox<>();
        cargarCreditosEnCombo();

        txtValor = new JTextField(15);
        txtValor.setEditable(true);

        JButton btnGuardar = new JButton("Guardar Pago");
        btnGuardar.addActionListener(e -> guardarPago());

        gbc.insets = new Insets(10,10,10,10);
        gbc.anchor = GridBagConstraints.WEST;

        // ====== Fila 0: Crédito ======
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblCredito, gbc);

        gbc.gridx = 1;
        panel.add(comboCredito, gbc);

        // ====== Fila 1: Valor Pago ======
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblValor, gbc);

        gbc.gridx = 1;
        panel.add(txtValor, gbc);

        // ====== Fila 2: Botón Guardar ======
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGuardar, gbc);

        getContentPane().add(panel, BorderLayout.CENTER);
    }

    // Aquí lleno el combo con información de cada crédito.
    // Para mostrar "NOMBRE - MONTO" necesito saber:
    //   - el crédito (id, montoTotal)
    //   - el cliente dueño de ese crédito (nombre)
    //
    // CreditoDAO NO sabe el nombre del cliente, solo tiene cliente_id.
    // Entonces hago:
    //   1. listar todos los créditos
    //   2. por cada crédito, pedir el cliente dueño al ClienteDAO
    //   3. crear un objeto CreditoOpcion con ambos datos
    private void cargarCreditosEnCombo() {
        comboCredito.removeAllItems();

        List<Credito> creditos = creditoDAO.listarTodosLosCreditos();

        for (Credito cr : creditos) {
            Cliente dueno = clienteDAO.obtenerClientePorId(cr.getClienteId());
            comboCredito.addItem(new CreditoOpcion(cr, dueno));
        }
    }

    // Aquí guardo el pago usando lo que el usuario digitó + la fecha automática.
    private void guardarPago() {
        try {
            CreditoOpcion seleccion = (CreditoOpcion) comboCredito.getSelectedItem();

            if (seleccion == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Debes seleccionar un crédito.",
                        "Validación",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Aquí obtengo el crédito real que está asociado a la opción seleccionada.
            Credito creditoSeleccionado = seleccion.getCredito();
            int creditoId = creditoSeleccionado.getId();

            double valorPago = Double.parseDouble(txtValor.getText().trim());

            // Fecha automática actual en formato YYYY-MM-DD
            String fechaHoy = LocalDate.now().toString();

            Pago pago = new Pago(
                    0,
                    creditoId,
                    valorPago,
                    fechaHoy
            );

            int nuevoId = pagoDAO.insertarPago(pago);

            if (nuevoId > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Pago registrado con ID: " + nuevoId,
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );
                limpiar();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo registrar el pago en la base de datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "El valor del pago debe ser numérico.",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error interno al guardar el pago: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Aquí limpio el campo de valor del pago y dejo listo para el siguiente registro.
    private void limpiar() {
        txtValor.setText("");
        SwingUtilities.invokeLater(() -> txtValor.requestFocusInWindow());
    }

    /*
    Aquí defino una clase interna para representar cada opción de crédito en el combo.
    Yo hago esto como clase interna privada porque sólo tiene sentido dentro de PagoForm.

    Esta clase guarda:
    - el Crédito original (para obtener id, montoTotal, etc.)
    - el Cliente dueño de ese crédito (para mostrar el nombre en pantalla)

    toString() controla cómo se ve la opción en el JComboBox.
    */
    private static class CreditoOpcion {

        private final Credito credito;
        private final Cliente cliente;

        public CreditoOpcion(Credito credito, Cliente cliente) {
            this.credito = credito;
            this.cliente = cliente;
        }

        public Credito getCredito() {
            return credito;
        }

        @Override
        public String toString() {
            String nombreCliente = (cliente != null ? cliente.getNombre() : "CLIENTE?");
            return nombreCliente + " - $" + credito.getMontoTotal();
        }
    }
}