package usc.edu.microfinapp.domain.exceptions;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí creo una excepción personalizada de validación.
La uso cuando algún dato de entrada no cumple las reglas de negocio,
por ejemplo un nombre muy corto.
*/

public class ValidationException extends Exception {

    // Aquí creo el constructor para guardar el mensaje de error.
    public ValidationException(String message) {
        super(message);
    }
}