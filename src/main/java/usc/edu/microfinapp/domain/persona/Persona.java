package usc.edu.microfinapp.domain.persona;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí defino la clase abstracta Persona. La dejo abstracta porque en mi sistema
yo nunca quiero crear “una Persona genérica”, siempre quiero un tipo concreto
(por ejemplo Cliente). Así demuestro herencia y también voy a usar
polimorfismo obligando a que cada subclase se sepa describir.
*/

public abstract class Persona {

    // Aquí guardo un id interno que normalmente viene de la BD.
    protected int id;

    // Aquí guardo el nombre completo.
    protected String nombre;

    // Aquí guardo el número de documento / cédula.
    protected String cc;

    // Aquí creo el constructor vacío por compatibilidad con JDBC, frameworks, etc.
    public Persona() {}

    // Aquí creo el constructor completo para cuando ya conozco todos los datos.
    public Persona(int id, String nombre, String cc) {
        this.id = id;
        this.nombre = nombre;
        this.cc = cc;
    }

    // Aquí retorno el id único dentro del sistema.
    public int getId() {
        return id;
    }

    // Aquí actualizo el id (por ejemplo, después de insertar en SQLite y recuperar AUTOINCREMENT).
    public void setId(int id) {
        this.id = id;
    }

    // Aquí retorno el nombre.
    public String getNombre() {
        return nombre;
    }

    // Aquí actualizo el nombre.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Aquí retorno la cédula.
    public String getCc() {
        return cc;
    }

    // Aquí actualizo la cédula.
    public void setCc(String cc) {
        this.cc = cc;
    }

    // Aquí defino un método abstracto que obliga a las subclases a describirse.
    // Esto soporta polimorfismo porque cada tipo de Persona responde distinto.
    public abstract String descripcionCorta();
}