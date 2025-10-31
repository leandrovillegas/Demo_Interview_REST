CREATE TABLE IF NOT EXISTS fruit (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    quantity INTEGER NOT NULL,
    available BOOLEAN NOT NULL,
    brand VARCHAR(255) NOT NULL
);
