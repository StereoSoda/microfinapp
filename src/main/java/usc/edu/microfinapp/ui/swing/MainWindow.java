package usc.edu.microfinapp.ui.swing;

import usc.edu.microfinapp.application.BalanceService;
import usc.edu.microfinapp.application.cliente.ClienteService;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;
import usc.edu.microfinapp.infrastructure.db.CreditoDAO;
import usc.edu.microfinapp.infrastructure.db.PagoDAO;
import usc.edu.microfinapp.infrastructure.db.Database;
import usc.edu.microfinapp.ui.swing.cliente.ClienteForm;
import usc.edu.microfinapp.ui.swing.cliente.ClientesListFrame;

import javax.swing.*;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino la ventana principal de la app de créditos.
Esta ventana cumple con:
- JFrame principal con un JDesktopPane (estilo MDI)
- Barra de menús
- JInternalFrame para Cliente, Crédito, Pago y Balance

Además, aquí inicializo la base de datos SQLite y me aseguro de que exista
el archivo finanzas.db y las tablas definidas en schema.sql.
*/

public class MainWindow extends JFrame {

    private final JDesktopPane desktopPane;

    // Servicios / DAOs que voy a inyectar en los formularios
    private final ClienteService clienteService;
    private final BalanceService balanceService;
    private final CreditoDAO creditoDAO;
    private final ClienteDAO clienteDAO;
    private final PagoDAO pagoDAO;

    public MainWindow() {
        super("MicroFinApp - Créditos y Pagos");

        // Aquí preparo la BD (crea finanzas.db si no existe y aplica schema.sql)
        Database.initSchema();

        // Aquí creo mis DAOs
        this.clienteDAO = new ClienteDAO();
        this.creditoDAO = new CreditoDAO();
        this.pagoDAO = new PagoDAO();

        // Aquí creo mis servicios de aplicación
        this.clienteService = new ClienteService(clienteDAO);
        this.balanceService = new BalanceService(creditoDAO, pagoDAO, clienteDAO);

        // Aquí inicializo el escritorio MDI
        this.desktopPane = new JDesktopPane();
        setContentPane(desktopPane);

        // Aquí agrego la barra de menús
        setJMenuBar(crearMenuBar());

        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centro la ventana
    }

    // Aquí construyo el menú superior
    private JMenuBar crearMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menú Gestión
        JMenu menuGestion = new JMenu("Gestión");

        JMenuItem itemCliente = new JMenuItem("Registrar Cliente");
        itemCliente.addActionListener(e -> abrirClienteForm());

        JMenuItem itemClienteLista = new JMenuItem("Ver / Editar Clientes");
        itemClienteLista.addActionListener(e -> abrirClientesListFrame());

        JMenuItem itemCredito = new JMenuItem("Registrar Crédito");
        itemCredito.addActionListener(e -> abrirCreditoForm());

        JMenuItem itemPago = new JMenuItem("Registrar Pago");
        itemPago.addActionListener(e -> abrirPagoForm());

        menuGestion.add(itemCliente);
        menuGestion.add(itemClienteLista);
        menuGestion.add(itemCredito);
        menuGestion.add(itemPago);

        // Menú Reportes
        JMenu menuReportes = new JMenu("Reportes");

        JMenuItem itemBalance = new JMenuItem("Balance por Cliente");
        itemBalance.addActionListener(e -> abrirBalanceView());

        menuReportes.add(itemBalance);

        // Menú Salir
        JMenu menuSalir = new JMenu("Salir");
        JMenuItem itemSalir = new JMenuItem("Cerrar aplicación");
        itemSalir.addActionListener(e -> System.exit(0));
        menuSalir.add(itemSalir);

        menuBar.add(menuGestion);
        menuBar.add(menuReportes);
        menuBar.add(menuSalir);

        return menuBar;
    }

    // Aquí abro el formulario interno de Cliente
    private void abrirClienteForm() {
        ClienteForm form = new ClienteForm(clienteService);
        desktopPane.add(form);
        form.setVisible(true);
        try { form.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
    }

    // Aquí abro el formulario interno de Crédito
    private void abrirCreditoForm() {
        CreditoForm form = new CreditoForm(creditoDAO, clienteDAO);
        desktopPane.add(form);
        form.setVisible(true);
        try { form.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
    }

    // Aquí abro el formulario interno de Pago
    private void abrirPagoForm() {
        PagoForm form = new PagoForm(pagoDAO, creditoDAO, clienteDAO);
        desktopPane.add(form);
        form.setVisible(true);
        try { form.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
    }

    // Aquí abro la vista de Balance por Cliente
    private void abrirBalanceView() {
        BalanceView view = new BalanceView(balanceService);
        desktopPane.add(view);
        view.setVisible(true);
        try { view.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
    }

    private void abrirClientesListFrame() {
        ClientesListFrame frame = new ClientesListFrame(clienteDAO, clienteService);
        desktopPane.add(frame);
        frame.setVisible(true);
        try { frame.setSelected(true); } catch (java.beans.PropertyVetoException ignored) {}
    }
}