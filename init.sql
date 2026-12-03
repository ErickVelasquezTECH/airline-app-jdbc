DROP DATABASE IF EXISTS airline;
CREATE DATABASE airline;

CREATE USER IF NOT EXISTS 'airline'@'%' IDENTIFIED BY 'airline';
GRANT ALL PRIVILEGES ON airline.* TO 'airline'@'%';

USE airline;

CREATE TABLE airline
(
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE flight
(
    id            INT AUTO_INCREMENT PRIMARY KEY,
    airline_id    INT          NOT NULL,
    number_flight INT          NOT NULL,
    origin        VARCHAR(100) NOT NULL,
    destination   VARCHAR(100) NOT NULL,
    boarding_gate VARCHAR(20)  NOT NULL,
    UNIQUE (airline_id, number_flight),
    FOREIGN KEY (airline_id) REFERENCES airline (id)
);

CREATE TABLE passenger
(
    id      INT AUTO_INCREMENT PRIMARY KEY,
    nif     VARCHAR(20)  NOT NULL UNIQUE,
    name    VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL
);

CREATE TABLE flight_passenger
(
    flight_id    INT NOT NULL,
    passenger_id INT NOT NULL,
    seat         INT NOT NULL,
    PRIMARY KEY (flight_id, passenger_id),
    UNIQUE (flight_id, seat),
    CHECK (seat > 0),
    FOREIGN KEY (flight_id) REFERENCES flight (id),
    FOREIGN KEY (passenger_id) REFERENCES passenger (id)
);

INSERT INTO airline (name)
VALUES ('Iberia'),
       ('LATAM');

INSERT INTO flight (airline_id, number_flight, origin, destination, boarding_gate)
VALUES (1, 101, 'Madrid', 'Lima', 'A1'),
       (2, 102, 'Lima', 'Madrid', 'B1');

INSERT INTO passenger (nif, name, surname)
VALUES ('00000001R', 'Juan', 'Perez'),
       ('00000002W', 'Ana', 'Garcia');

INSERT INTO flight_passenger
VALUES (1, 1, 10),
       (1, 2, 11),
       (2, 1, 5);
1, 5);