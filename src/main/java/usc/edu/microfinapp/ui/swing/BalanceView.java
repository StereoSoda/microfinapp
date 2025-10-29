package usc.edu.microfinapp.ui.swing;

import usc.edu.microfinapp.application.BalanceRow;
import usc.edu.microfinapp.application.BalanceService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo la ventana interna de "Balance por Cliente".
Antes yo tenía algo muy sencillo que pedía un ID y mostraba números.
Ahora hago algo más útil: mostrar una tabla con TODOS los clientes
y su respectivo estado financiero.

Columnas:
- CC
- Nombre
- Total Adeudado
- Total Pagado
- Saldo

Reglas de color para la fila:
- Verde: el cliente no tiene créditos (adeudado = 0)
- Rojo: el cliente sí tiene créditos pero no ha pagado nada (adeudado > 0 y pagado == 0)
- Normal: cualquier otro caso
*/

public class BalanceView extends JInternalFrame {

    private final BalanceService balanceService;

    private JTable table;
    private DefaultTableModel tableModel;

    // Aquí guardo en memoria las filas calculadas para poder consultarlas en el renderer.
    private List<BalanceRow> filasBalance;

    public BalanceView(BalanceService balanceService) {
        super("Balance por Cliente", true, true, true, true);
        this.balanceService = balanceService;

        initComponents();
        cargarDatosTabla();

        setSize(700, 400);
        setVisible(true);
    }

    // Aquí armo la interfaz: básicamente un JScrollPane con una JTable adentro.
    private void initComponents() {
        // Aquí creo el modelo de la tabla con columnas fijas.
        tableModel = new DefaultTableModel(
                new Object[]{"CC", "Nombre", "Total Adeudado", "Total Pagado", "Saldo"},
                0
        ) {
            // Aquí hago que las celdas NO sean editables por el usuario.
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Aquí creo la JTable y le asigno un renderer custom para pintar filas.
        table = new JTable(tableModel) {

            // Aquí sobreescribo prepareRenderer para colorear filas completas según reglas.
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component comp = super.prepareRenderer(renderer, row, column);

                if (row < filasBalance.size()) {
                    BalanceRow br = filasBalance.get(row);

                    if (br.isSinCreditos()) {
                        // Cliente sin créditos = verde
                        comp.setBackground(new Color(200, 255, 200));
                    } else if (br.isConCreditosSinPagos()) {
                        // Tiene créditos y no ha pagado nada = rojo suave
                        comp.setBackground(new Color(255, 200, 200));
                    } else {
                        // Caso normal = fondo blanco
                        comp.setBackground(Color.WHITE);
                    }
                } else {
                    comp.setBackground(Color.WHITE);
                }

                // Para que el texto siempre se vea legible
                comp.setForeground(Color.BLACK);

                return comp;
            }
        };

        // Mejoramos un poco la vista de tabla
        table.setFillsViewportHeight(true);
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // También pongo un botón "Refrescar" arriba por si acaso
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarDatosTabla());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.add(btnRefrescar);

        getContentPane().add(topPanel, BorderLayout.NORTH);
    }

    // Aquí llamo al servicio para traer el balance de TODOS los clientes,
    // limpio el modelo de la tabla y vuelvo a llenarlo.
    private void cargarDatosTabla() {
        filasBalance = balanceService.obtenerBalanceTodos();

        // Limpio filas existentes del modelo
        tableModel.setRowCount(0);

        for (BalanceRow br : filasBalance) {
            Object[] filaUI = new Object[]{
                    br.getCc(),
                    br.getNombre(),
                    br.getTotalAdeudado(),
                    br.getTotalPagado(),
                    br.getSaldo()
            };
            tableModel.addRow(filaUI);
        }
    }
}