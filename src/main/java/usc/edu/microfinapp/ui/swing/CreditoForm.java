package usc.edu.microfinapp.ui.swing;

import usc.edu.microfinapp.domain.credito.Credito;
import usc.edu.microfinapp.domain.persona.Cliente;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;
import usc.edu.microfinapp.infrastructure.db.CreditoDAO;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino el formulario interno para registrar un crédito.
*/

public class CreditoForm extends JInternalFrame {

    // Aquí guardo las dependencias para acceso a BD.
    private final CreditoDAO creditoDAO;
    private final ClienteDAO clienteDAO;

    // Componentes gráficos
    private JComboBox<ClienteOpcion> comboCliente;
    private JTextField txtMonto;

    public CreditoForm(CreditoDAO creditoDAO, ClienteDAO clienteDAO) {
        super("Registrar Crédito", true, true, true, true);
        this.creditoDAO = creditoDAO;
        this.clienteDAO = clienteDAO;

        initComponents();

        // Aquí fijo el tamaño de la ventana interna y la hago visible.
        setSize(420, 220);
        setVisible(true);

        // Aquí pongo el foco inicial en el campo monto para que el usuario pueda tipear de una.
        SwingUtilities.invokeLater(() -> txtMonto.requestFocusInWindow());
    }

    // Aquí creo la interfaz visual del formulario (sin campo de fecha).
    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblCliente = new JLabel("Cliente:");
        JLabel lblMonto = new JLabel("Monto Total:");

        comboCliente = new JComboBox<>();
        cargarClientesEnCombo();

        txtMonto = new JTextField(15);
        // Aquí digo explícitamente que el campo monto es editable.
        txtMonto.setEditable(true);

        JButton btnGuardar = new JButton("Guardar Crédito");
        btnGuardar.addActionListener(e -> guardarCredito());

        gbc.insets = new Insets(10,10,10,10);
        gbc.anchor = GridBagConstraints.WEST;

        // ====== Fila 0: Cliente ======
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblCliente, gbc);

        gbc.gridx = 1;
        panel.add(comboCliente, gbc);

        // ====== Fila 1: Monto ======
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblMonto, gbc);

        gbc.gridx = 1;
        panel.add(txtMonto, gbc);

        // ====== Fila 2: Botón Guardar ======
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGuardar, gbc);

        getContentPane().add(panel, BorderLayout.CENTER);
    }

    // Aquí lleno el combo de clientes usando la base de datos.
    // Muestro "CC - NOMBRE" pero por dentro conservo el Cliente completo (incluye id).
    private void cargarClientesEnCombo() {
        List<Cliente> clientes = clienteDAO.listarClientes();
        comboCliente.removeAllItems();
        for (Cliente c : clientes) {
            comboCliente.addItem(new ClienteOpcion(c));
        }
    }

    // Aquí creo el objeto Credito y lo guardo en SQLite.
    // La fecha ya no la pide el usuario: uso LocalDate.now().
    private void guardarCredito() {
        try {
            ClienteOpcion seleccion = (ClienteOpcion) comboCliente.getSelectedItem();

            if (seleccion == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Debes seleccionar un cliente.",
                        "Validación",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Cliente clienteSeleccionado = seleccion.getCliente();
            int clienteId = clienteSeleccionado.getId();

            double monto = Double.parseDouble(txtMonto.getText().trim());

            // Aquí genero la fecha actual automáticamente.
            String fechaHoy = LocalDate.now().toString();

            Credito credito = new Credito(
                    0,
                    clienteId,
                    monto,
                    fechaHoy
            );

            int nuevoId = creditoDAO.insertarCredito(credito);

            if (nuevoId > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Crédito creado con ID: " + nuevoId,
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );
                limpiar();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo crear el crédito en la base de datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {
            // Aquí manejo el caso donde el monto no es número válido.
            JOptionPane.showMessageDialog(
                    this,
                    "El monto debe ser numérico.",
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (Exception ex) {
            // Aquí manejo cualquier otro error que pueda pasar en tiempo de ejecución.
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Error interno al guardar el crédito: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Aquí limpio el campo monto y dejo listo para registrar otro crédito.
    private void limpiar() {
        txtMonto.setText("");
        // No limpio el combo porque normalmente sigo cargando créditos
        // para el mismo cliente seleccionado.
        SwingUtilities.invokeLater(() -> txtMonto.requestFocusInWindow());
    }

    /*
    Aquí defino una clase interna para representar cada opción en el combo de clientes.
    Yo hago esto interno (en vez de un archivo aparte) porque esta clase solo tiene
    sentido dentro del formulario de crédito.

    La gracia es que Swing llama a toString() para pintar cada opción en el JComboBox.
    Entonces aquí puedo controlar que se muestre "CC - NOMBRE", pero sigo guardando
    el objeto Cliente real, que tiene el id que necesito para la base de datos.
    */
    private static class ClienteOpcion {

        private final Cliente cliente;

        public ClienteOpcion(Cliente cliente) {
            this.cliente = cliente;
        }

        // Aquí retorno el cliente original para poder leer el id al guardar.
        public Cliente getCliente() {
            return cliente;
        }

        // Aquí defino lo que ve el usuario en la lista desplegable.
        @Override
        public String toString() {
            return cliente.getCc() + " - " + cliente.getNombre();
        }
    }
}