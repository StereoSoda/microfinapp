package usc.edu.microfinapp.infrastructure.db;

import usc.edu.microfinapp.domain.persona.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo el DAO de Cliente. Este DAO es el que habla directo con SQLite
para crear y consultar clientes. Así yo separo el acceso a datos de la
lógica de negocio.
*/

public class ClienteDAO {

    // Aquí inserto un cliente nuevo en la BD y retorno el id generado.
    public int insertarCliente(Cliente c) {
        String sql = "INSERT INTO cliente (nombre, cc, direccion, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCc());
            ps.setString(3, c.getDireccion());
            ps.setString(4, c.getTelefono());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int nuevoId = rs.getInt(1);
                c.setId(nuevoId);
                return nuevoId;
            }
        } catch (SQLException e) {
            // Aquí manejo errores de BD.
            e.printStackTrace();
        }
        return -1;
    }

    // Aquí traigo un cliente específico por id.
    public Cliente obtenerClientePorId(int idBuscado) {
        String sql = "SELECT id, nombre, cc, direccion, telefono FROM cliente WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idBuscado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("cc"),
                        rs.getString("direccion"),
                        rs.getString("telefono")
                );
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Aquí retorno todos los clientes registrados. Lo voy a usar para poblar tablas en Swing.
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, cc, direccion, telefono FROM cliente";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("cc"),
                        rs.getString("direccion"),
                        rs.getString("telefono")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Aquí actualizo un cliente existente en la BD.
    // Yo retorno true si se actualizó al menos 1 fila.
    public boolean actualizarCliente(Cliente c) {
        String sql = "UPDATE cliente SET nombre = ?, cc = ?, direccion = ?, telefono = ? WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCc());
            ps.setString(3, c.getDireccion());
            ps.setString(4, c.getTelefono());
            ps.setInt(5, c.getId());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}