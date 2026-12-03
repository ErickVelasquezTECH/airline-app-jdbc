package org.airlineApp.apps;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.readers.AirlineReader;

import java.util.Scanner;

@AllArgsConstructor
public class AirlineMenuApp implements App {
    private final Scanner scanner;
    private final AirlineReader airlineReader;

    @Override
    public void run() {
        Airline airline = airlineReader.read();

        while (true) {
            switch (chooseOption()) {
                case 1 -> airline.showFlights();
                case 2 -> showFlightsByOrigin(airline);
                case 3 -> showFlightsByNif(airline);
                case 4 -> showPassengerSeat(airline);
                case 5 -> assignPassengerSeat(airline);
                case 6 -> {
                    return;
                }
                default -> System.out.println("Elige una opción del 1 al 6.");
            }
        }
    }

    private void showFlightsByOrigin(Airline airline) {
        System.out.println("Dime el origen");
        airline.showFlightsFromOrigin(scanner.nextLine().strip());
    }

    private void showFlightsByNif(Airline airline) {
        airline.showPassengerFlights(askNif());
    }

    private void showPassengerSeat(Airline airline) {
        Flight flight = askFlight(airline);
        if (flight == null) {
            return;
        }

        Integer seat = flight.getPassengerSeat(askNif());
        if (seat == null) {
            System.out.println("El pasajero no está registrado en el vuelo");
            return;
        }
        System.out.println("El asiento asignado es: " + seat);
    }

    private void assignPassengerSeat(Airline airline) {
        Flight flight = askFlight(airline);
        if (flight == null) {
            return;
        }

        String nif = askNif();
        if (!flight.hasPassenger(nif)) {
            System.out.println("El pasajero no está registrado en el vuelo");
            return;
        }

        int seat = readInt("Introduce un asiento");
        if (flight.updateSeatNumber(nif, seat)) {
            System.out.println("Asiento asignado");
        } else {
            System.out.println("El asiento debe ser positivo y estar libre");
        }
    }

    private Flight askFlight(Airline airline) {
        int flightNumber = readInt("Introduce el número de vuelo");
        Flight flight = airline.findFlight(flightNumber);
        if (flight == null) {
            System.out.println("El vuelo no existe");
        }
        return flight;
    }

    private String askNif() {
        System.out.println("Introduce un NIF");
        return scanner.nextLine().strip();
    }

    private int chooseOption() {
        System.out.println("""
                1. Mostrar todos los vuelos
                2. Mostrar vuelos por origen
                3. Mostrar vuelos por NIF del pasajero
                4. Mostrar asiento del pasajero
                5. Cambiar asiento del pasajero
                6. Salir""");
        return readInt("Elige una opción");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().strip());
            } catch (NumberFormatException ignored) {
                System.out.println("Introduce un número entero.");
            }
        }
    }
}
