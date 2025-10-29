package usc.edu.microfinapp.application.cliente;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo una clase para representar el resultado de intentar registrar un cliente.
Yo hago esto porque quiero devolver a la interfaz gráfica no solo el ID generado
cuando todo sale bien, sino también un mensaje concreto de error cuando algo falla.
*/

public class ClienteCreateResult {

    // Aquí digo si la operación fue exitosa o no.
    private final boolean success;

    // Aquí guardo el ID generado por la BD cuando todo sale bien.
    private final int idGenerado;

    // Aquí guardo el mensaje de error específico cuando algo sale mal.
    private final String errorMessage;

    // Aquí creo un resultado exitoso.
    public static ClienteCreateResult ok(int idGenerado) {
        return new ClienteCreateResult(true, idGenerado, null);
    }

    // Aquí creo un resultado fallido con mensaje de error.
    public static ClienteCreateResult fail(String errorMessage) {
        return new ClienteCreateResult(false, -1, errorMessage);
    }

    // Constructor privado porque quiero que usen los static builders de arriba.
    private ClienteCreateResult(boolean success, int idGenerado, String errorMessage) {
        this.success = success;
        this.idGenerado = idGenerado;
        this.errorMessage = errorMessage;
    }

    // Aquí retorno si todo salió bien.
    public boolean isSuccess() {
        return success;
    }

    // Aquí retorno el ID creado (solo válido si success == true).
    public int getIdGenerado() {
        return idGenerado;
    }

    // Aquí retorno el mensaje de error para mostrárselo al usuario.
    public String getErrorMessage() {
        return errorMessage;
    }
}