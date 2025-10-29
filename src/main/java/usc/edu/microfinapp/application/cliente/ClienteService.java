package usc.edu.microfinapp.application.cliente;

import usc.edu.microfinapp.domain.persona.Cliente;
import usc.edu.microfinapp.infrastructure.db.ClienteDAO;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-27

Aquí centralizo la lógica de clientes.
*/

public class ClienteService {

    private final ClienteDAO clienteDAO;

    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    // Aquí dejo una función interna para "normalizar" datos del cliente.
    // Yo hago esto para mantener los nombres en mayúsculas y quitar espacios basura,
    // pero ya NO lanzo excepción si algo está “mal”.
    private void normalizarDatos(Cliente c) {
        if (c.getNombre() != null) {
            c.setNombre(c.getNombre().trim().toUpperCase());
        }
        if (c.getCc() != null) {
            c.setCc(c.getCc().trim());
        }
        if (c.getDireccion() != null) {
            c.setDireccion(c.getDireccion().trim().toUpperCase());
        }
        if (c.getTelefono() != null) {
            c.setTelefono(c.getTelefono().trim());
        }
    }

    /*
    Aquí registro un cliente NUEVO en la base de datos.
    Retorno ClienteCreateResult con éxito o con mensaje de error técnico si algo revienta.
    Ya NO bloqueo por validaciones de negocio.
    */
    public ClienteCreateResult registrarCliente(Cliente c) {
        try {
            normalizarDatos(c);

            int id = clienteDAO.insertarCliente(c);

            if (id > 0) {
                return ClienteCreateResult.ok(id);
            } else {
                return ClienteCreateResult.fail("No se pudo insertar el cliente en la base de datos.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ClienteCreateResult.fail("Error interno al registrar el cliente: " + e.getMessage());
        }
    }

    /*
    Aquí actualizo un cliente EXISTENTE.
    Devuelvo un UpdateResult parecido: success true/false y mensaje.
    */
    public UpdateResult actualizarCliente(Cliente c) {
        try {
            normalizarDatos(c);

            boolean updated = clienteDAO.actualizarCliente(c);
            if (updated) {
                return UpdateResult.ok();
            } else {
                return UpdateResult.fail("No se pudo actualizar el cliente en la base de datos.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return UpdateResult.fail("Error interno al actualizar el cliente: " + e.getMessage());
        }
    }
}