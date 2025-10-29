package usc.edu.microfinapp.infrastructure.db;

import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/*
Identificación: 1151968750
Nombre: Daniel López
Fecha: 2025-10-26

Aquí manejo toda la conexión a SQLite.
- La base se llamará finanzas.db.
- El archivo de la DB vivirá en la raíz desde donde ejecuto la app.
- Si no existe, lo creo y aplico el schema.sql para crear las tablas.
*/

public class Database {

    // Aquí defino la ruta del archivo .db que quiero en la raíz del proyecto.
    private static final String DB_FILE_NAME = "finanzas.db";

    // Aquí construyo la URL JDBC de SQLite apuntando a ese archivo.
    private static final String URL = "jdbc:sqlite:" + DB_FILE_NAME;

    // Aquí obtengo una conexión nueva hacia la base de datos.
    public static Connection getConnection() throws SQLException {
        // El driver de SQLite (org.xerial.sqlite-jdbc) se registra solo cuando está en el classpath.
        return DriverManager.getConnection(URL);
    }

    // Aquí inicializo el esquema de la base de datos.
    public static void initSchema() {
        try {
            boolean nuevaDb = ensureDbFileExists();

            try (Connection conn = getConnection();
                 Statement st = conn.createStatement()) {

                // Siempre corro schema.sql con CREATE TABLE IF NOT EXISTS,
                // así garantizo que las tablas están listas incluso si la app ya existía.
                applySchemaFromResource(st);

                System.out.println("[OK] Esquema inicializado. BD = " + DB_FILE_NAME +
                        (nuevaDb ? " (creada nueva)" : " (ya existía)"));
            }

        } catch (Exception e) {
            System.err.println("[ERROR] No pude inicializar el esquema de BD.");
            e.printStackTrace();
        }
    }

    // Aquí verifico si el archivo .db existe físicamente.
    // Si no existe, lo creo vacío para que SQLite no falle.
    private static boolean ensureDbFileExists() throws Exception {
        File dbFile = new File(DB_FILE_NAME);

        if (!dbFile.exists()) {
            // Aquí creo el archivo en blanco físicamente. SQLite igual lo va a rellenar.
            boolean created = dbFile.createNewFile();
            if (!created) {
                System.err.println("[WARN] No pude crear el archivo " + DB_FILE_NAME +
                        " manualmente, pero intentaré continuar.");
            }
            return true; // era nuevo
        }
        return false; // ya existía
    }

    // Aquí leo el schema.sql que está en src/main/resources y ejecuto cada bloque separado por ';'
    private static void applySchemaFromResource(Statement st) throws Exception {
        InputStream is = Database.class.getClassLoader().getResourceAsStream("schema.sql");
        if (is == null) {
            throw new RuntimeException("No encontré schema.sql en resources. " +
                    "Asegúrate de tener src/main/resources/schema.sql dentro del proyecto.");
        }

        // Voy leyendo de a sentencia, separadas por ';'
        try (Scanner scanner = new Scanner(is).useDelimiter(";")) {
            while (scanner.hasNext()) {
                String sqlStatement = scanner.next().trim();
                if (!sqlStatement.isEmpty()) {
                    st.execute(sqlStatement + ";");
                }
            }
        }
    }
}