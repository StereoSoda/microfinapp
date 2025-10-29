package usc.edu.microfinapp.application.cliente;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-27

Aquí creo una clase resultado para operaciones de actualización.
Yo uso este resultado para saber desde la UI si la actualización del cliente
salió bien o si falló, y poder mostrar un mensaje al usuario.
*/

public class UpdateResult {

    private final boolean success;
    private final String errorMessage;

    private UpdateResult(boolean success, String errorMessage) {
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public static UpdateResult ok() {
        return new UpdateResult(true, null);
    }

    public static UpdateResult fail(String msg) {
        return new UpdateResult(false, msg);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}