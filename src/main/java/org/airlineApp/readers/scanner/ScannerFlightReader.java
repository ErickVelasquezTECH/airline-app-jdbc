package org.airlineApp.readers.scanner;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.FlightReader;
import org.airlineApp.readers.PassengerReader;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

@AllArgsConstructor
public class ScannerFlightReader implements FlightReader {
    private final Scanner scanner;
    private final PassengerReader passengerReader;

    @Override
    public Flight read() {
        System.out.println("DATOS DEL VUELO");
        int numberFlight = readInt(scanner, "Número de vuelo", 1);
        System.out.println("ORIGEN: ");
        String origin = scanner.nextLine().strip();
        System.out.println("DESTINO: ");
        String destination = scanner.nextLine().strip();
        System.out.println("Puerta de embarque: ");
        String boardingGate = scanner.nextLine().strip();
        Map<Integer, Passenger> passengersBySeat = readPassengersBySeat();
        return new Flight(numberFlight, origin, destination, boardingGate, passengersBySeat);
    }

    private Map<Integer, Passenger> readPassengersBySeat() {
        int passengerCount = readInt(scanner, "Nº de pasajeros", 0);
        Map<Integer, Passenger> passengersBySeat = new LinkedHashMap<>();
        Set<String> nifs = new HashSet<>();
        for (int i = 0; i < passengerCount; i++) {
            Passenger passenger = passengerReader.read();
            while (!nifs.add(passenger.getNif().toUpperCase(Locale.ROOT))) {
                System.out.println("Ese pasajero ya está registrado en el vuelo");
                passenger = passengerReader.read();
            }

            int seat = readInt(scanner, "Asiento", 1);
            while (passengersBySeat.containsKey(seat)) {
                seat = readInt(scanner, "Ese asiento está ocupado. Introduce otro", 1);
            }
            passengersBySeat.put(seat, passenger);
        }
        return passengersBySeat;
    }

    static int readInt(Scanner scanner, String prompt, int minimum) {
        while (true) {
            System.out.println(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().strip());
                if (value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Se muestra la misma indicación para los valores fuera de rango.
            }
            System.out.printf("Introduce un número entero mayor o igual que %d.%n", minimum);
        }
    }
}
