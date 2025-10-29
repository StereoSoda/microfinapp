package usc.edu.microfinapp.infrastructure.db;

import usc.edu.microfinapp.domain.pago.Pago;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí administro los pagos asociados a un crédito.
*/

public class PagoDAO {

    // Aquí inserto un nuevo pago para un crédito.
    public int insertarPago(Pago p) {
        String sql = "INSERT INTO pago (credito_id, valor_pago, fecha_pago) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, p.getCreditoId());
            ps.setDouble(2, p.getValorPago());
            ps.setString(3, p.getFechaPago());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int nuevoId = rs.getInt(1);
                p.setId(nuevoId);
                return nuevoId;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Aquí traigo todos los pagos de un crédito.
    public List<Pago> listarPagosPorCredito(int creditoId) {
        List<Pago> lista = new ArrayList<>();
        String sql = "SELECT id, credito_id, valor_pago, fecha_pago FROM pago WHERE credito_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, creditoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pago p = new Pago(
                        rs.getInt("id"),
                        rs.getInt("credito_id"),
                        rs.getDouble("valor_pago"),
                        rs.getString("fecha_pago")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}