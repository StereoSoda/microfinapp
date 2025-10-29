package usc.edu.microfinapp.infrastructure.db;

import usc.edu.microfinapp.domain.credito.Credito;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí manejo todo lo relacionado con los créditos en base de datos.
*/

public class CreditoDAO {

    // Aquí creo un crédito nuevo para un cliente.
    public int insertarCredito(Credito cr) {
        String sql = "INSERT INTO credito (cliente_id, monto_total, fecha_creacion) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, cr.getClienteId());
            ps.setDouble(2, cr.getMontoTotal());
            ps.setString(3, cr.getFechaCreacion());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int nuevoId = rs.getInt(1);
                cr.setId(nuevoId);
                return nuevoId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Aquí traigo todos los créditos de un cliente.
    public List<Credito> listarCreditosPorCliente(int clienteId) {
        List<Credito> lista = new ArrayList<>();
        String sql = "SELECT id, cliente_id, monto_total, fecha_creacion FROM credito WHERE cliente_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Credito cr = new Credito(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getDouble("monto_total"),
                        rs.getString("fecha_creacion")
                );
                lista.add(cr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Aquí retorno TODOS los créditos existentes en la bd.
    // Hago este método para poder poblar el combo de créditos en PagoForm.
    public List<Credito> listarTodosLosCreditos() {
        List<Credito> lista = new ArrayList<>();
        String sql = "SELECT id, cliente_id, monto_total, fecha_creacion FROM credito";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Credito cr = new Credito(
                        rs.getInt("id"),
                        rs.getInt("cliente_id"),
                        rs.getDouble("monto_total"),
                        rs.getString("fecha_creacion")
                );
                lista.add(cr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}