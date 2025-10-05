CREATE SCHEMA IF NOT EXISTS my_schema4;

CREATE TABLE IF NOT EXISTS my_schema4.players (
    id SERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255),
    score INTEGER
);