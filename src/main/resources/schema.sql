CREATE TABLE IF NOT EXISTS cliente (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    cc TEXT NOT NULL UNIQUE,
    direccion TEXT,
    telefono TEXT
);

CREATE TABLE IF NOT EXISTS credito (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id INTEGER NOT NULL,
    monto_total REAL NOT NULL,
    fecha_creacion TEXT NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

CREATE TABLE IF NOT EXISTS pago (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    credito_id INTEGER NOT NULL,
    valor_pago REAL NOT NULL,
    fecha_pago TEXT NOT NULL,
    FOREIGN KEY (credito_id) REFERENCES credito(id)
);