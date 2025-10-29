package usc.edu.microfinapp.ui.swing.cliente;

import usc.edu.microfinapp.application.cliente.ClienteService;
import usc.edu.microfinapp.domain.persona.Cliente;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-27

Aquí hago una ventana interna que me lista todos los clientes en una tabla.
Desde aquí puedo seleccionar uno y editarlo.

Yo hago esto para tener una administración básica de clientes:
- verlos todos
- seleccionar uno
- abrir un diálogo de edición
- guardar cambios en la BD
- refrescar la tabla
*/

public class ClientesListFrame extends JInternalFrame {

    private final ClienteDAO clienteDAO;
    private final ClienteService clienteService;

    private JTable table;
    private DefaultTableModel tableModel;

    public ClientesListFrame(ClienteDAO clienteDAO, ClienteService clienteService) {
        super("Clientes Registrados", true, true, true, true);
        this.clienteDAO = clienteDAO;
        this.clienteService = clienteService;

        initComponents();
        cargarClientes();

        setSize(700, 400);
        setVisible(true);
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "CC", "Nombre", "Dirección", "Teléfono"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                // La edición no se hace directo en tabla, sino con el diálogo
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(22);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton btnEditar = new JButton("Editar seleccionado");
        btnEditar.addActionListener(e -> editarSeleccionado());

        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarClientes());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.add(btnRefrescar);
        topPanel.add(btnEditar);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(topPanel, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    // Aquí cargo todos los clientes desde SQLite y lleno la tabla.
    private void cargarClientes() {
        tableModel.setRowCount(0);

        List<Cliente> clientes = clienteDAO.listarClientes();
        for (Cliente c : clientes) {
            tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getCc(),
                    c.getNombre(),
                    c.getDireccion(),
                    c.getTelefono()
            });
        }
    }

    // Aquí abro el diálogo de edición para el cliente seleccionado.
    private void editarSeleccionado() {
        int fila = table.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Primero selecciona un cliente en la tabla.",
                    "Atención",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Extraigo los datos actuales de la fila seleccionada para reconstruir el Cliente.
        int id = (Integer) tableModel.getValueAt(fila, 0);
        String cc = (String) tableModel.getValueAt(fila, 1);
        String nombre = (String) tableModel.getValueAt(fila, 2);
        String direccion = (String) tableModel.getValueAt(fila, 3);
        String telefono = (String) tableModel.getValueAt(fila, 4);

        Cliente clienteEditable = new Cliente(id, nombre, cc, direccion, telefono);

        // Abro el diálogo modal de edición
        ClienteEditDialog dialog = new ClienteEditDialog(
                SwingUtilities.getWindowAncestor(this), // padre del diálogo
                clienteService,
                clienteEditable
        );
        dialog.setVisible(true);

        // Si se guardó con éxito, refresco la tabla para mostrar los cambios.
        if (dialog.isGuardadoExitoso()) {
            cargarClientes();
        }
    }
}