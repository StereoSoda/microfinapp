package usc.edu.microfinapp.domain.persona;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino la clase Cliente. Cliente extiende Persona porque un cliente es una
persona pero con datos propios como dirección y teléfono. Aquí ya aplico herencia.
También implemento descripcionCorta() para mostrar polimorfismo.
*/

public class Cliente extends Persona {

    // Aquí guardo la dirección del cliente.
    private String direccion;

    // Aquí guardo el teléfono de contacto.
    private String telefono;

    // Constructor vacío.
    public Cliente() {}

    // Constructor completo.
    public Cliente(int id, String nombre, String cc, String direccion, String telefono) {
        super(id, nombre, cc);
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Aquí retorno la dirección actual.
    public String getDireccion() {
        return direccion;
    }

    // Aquí actualizo la dirección.
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // Aquí retorno el teléfono actual.
    public String getTelefono() {
        return telefono;
    }

    // Aquí actualizo el teléfono.
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String descripcionCorta() {
        return "Cliente " + nombre + " (" + cc + ")";
    }

    // Aquí devuelvo información legible del objeto para depurar/imprimir.
    @Override
    public String toString() {
        return "Cliente{id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cc='" + cc + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}