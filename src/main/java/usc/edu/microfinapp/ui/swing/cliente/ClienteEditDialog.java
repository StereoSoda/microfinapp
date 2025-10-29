package usc.edu.microfinapp.ui.swing.cliente;

import usc.edu.microfinapp.application.cliente.ClienteService;
import usc.edu.microfinapp.application.cliente.UpdateResult;
import usc.edu.microfinapp.domain.persona.Cliente;

import javax.swing.*;
import java.awt.*;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-27

Aquí hago una ventana modal (JDialog) para editar un cliente existente.
La idea es: yo recibo el cliente seleccionado de la tabla, dejo que el usuario
cambie los campos, y cuando presionan Guardar llamo al service para actualizar.
*/

public class ClienteEditDialog extends JDialog {

    private final ClienteService clienteService;
    private final Cliente clienteEditable;

    private JTextField txtNombre;
    private JTextField txtCc;
    private JTextField txtDireccion;
    private JTextField txtTelefono;

    private boolean guardadoExitoso = false;

    public ClienteEditDialog(Window parent, ClienteService clienteService, Cliente clienteEditable) {
        super(parent, "Editar Cliente", ModalityType.APPLICATION_MODAL);
        this.clienteService = clienteService;
        this.clienteEditable = clienteEditable;

        initComponents();
        setSize(400, 280);
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblCc = new JLabel("CC:");
        JLabel lblDireccion = new JLabel("Dirección:");
        JLabel lblTelefono = new JLabel("Teléfono:");

        txtNombre = new JTextField(20);
        txtCc = new JTextField(20);
        txtDireccion = new JTextField(20);
        txtTelefono = new JTextField(20);

        // Aquí lleno los campos con la info actual del cliente que estoy editando.
        txtNombre.setText(clienteEditable.getNombre());
        txtCc.setText(clienteEditable.getCc());
        txtDireccion.setText(clienteEditable.getDireccion());
        txtTelefono.setText(clienteEditable.getTelefono());

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> guardarCambios());

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> {
            guardadoExitoso = false;
            dispose();
        });

        gbc.insets = new Insets(5,5,5,5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx=0; gbc.gridy=0;
        panel.add(lblNombre, gbc);
        gbc.gridx=1;
        panel.add(txtNombre, gbc);

        gbc.gridx=0; gbc.gridy=1;
        panel.add(lblCc, gbc);
        gbc.gridx=1;
        panel.add(txtCc, gbc);

        gbc.gridx=0; gbc.gridy=2;
        panel.add(lblDireccion, gbc);
        gbc.gridx=1;
        panel.add(txtDireccion, gbc);

        gbc.gridx=0; gbc.gridy=3;
        panel.add(lblTelefono, gbc);
        gbc.gridx=1;
        panel.add(txtTelefono, gbc);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(btnGuardar);
        bottom.add(btnCancelar);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);
    }

    // Aquí aplico los cambios y llamo al service.
    private void guardarCambios() {
        // Actualizo el objeto clienteEditable con lo que digitó el usuario.
        clienteEditable.setNombre(txtNombre.getText());
        clienteEditable.setCc(txtCc.getText());
        clienteEditable.setDireccion(txtDireccion.getText());
        clienteEditable.setTelefono(txtTelefono.getText());

        UpdateResult result = clienteService.actualizarCliente(clienteEditable);

        if (result.isSuccess()) {
            guardadoExitoso = true;
            JOptionPane.showMessageDialog(
                    this,
                    "Cliente actualizado correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    result.getErrorMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Aquí le doy a la tabla una forma de saber si se guardó o no para refrescar.
    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }
}