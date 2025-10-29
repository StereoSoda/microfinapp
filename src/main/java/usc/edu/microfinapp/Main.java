package usc.edu.microfinapp;

import usc.edu.microfinapp.ui.swing.MainWindow;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Aquí creo la ventana principal de la aplicación.
            MainWindow window = new MainWindow();

            window.setVisible(true);
        });
    }
}