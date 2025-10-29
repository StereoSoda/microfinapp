package usc.edu.microfinapp.ui.swing.cliente;

import usc.edu.microfinapp.application.cliente.ClienteCreateResult;
import usc.edu.microfinapp.application.cliente.ClienteService;
import usc.edu.microfinapp.domain.persona.Cliente;

import javax.swing.*;
import java.awt.*;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo un JInternalFrame para registrar clientes.
Ahora mejoro el manejo de errores para mostrar exactamente qué campo falló,
aprovechando que ClienteService me devuelve un ClienteCreateResult con el
mensaje de validación específico.
*/

public class ClienteForm extends JInternalFrame {

    private final ClienteService clienteService;

    private JTextField txtNombre;
    private JTextField txtCc;
    private JTextField txtDireccion;
    private JTextField txtTelefono;

    public ClienteForm(ClienteService clienteService) {
        super("Registro de Cliente", true, true, true, true);
        this.clienteService = clienteService;

        initComponents();
        setSize(400, 300);
        setVisible(true);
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

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarCliente());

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

        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGuardar, gbc);

        getContentPane().add(panel, BorderLayout.CENTER);
    }

    // Aquí capturo los datos de la UI, invoco al service y muestro feedback detallado.
    private void guardarCliente() {

        // Aquí creo el objeto Cliente con la info que digitó el usuario.
        Cliente c = new Cliente(
                0,
                txtNombre.getText(),
                txtCc.getText(),
                txtDireccion.getText(),
                txtTelefono.getText()
        );

        // Aquí llamo al service que valida, guarda e informa el resultado.
        ClienteCreateResult result = clienteService.registrarCliente(c);

        if (result.isSuccess()) {
            // Éxito: muestro el ID generado y limpio el formulario.
            JOptionPane.showMessageDialog(
                    this,
                    "Cliente guardado con ID: " + result.getIdGenerado(),
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );
            limpiarFormulario();
        } else {
            // Error: muestro el mensaje específico retornado por el service.
            JOptionPane.showMessageDialog(
                    this,
                    result.getErrorMessage(),
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Aquí limpio todos los campos después de guardar con éxito.
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtCc.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
    }
}