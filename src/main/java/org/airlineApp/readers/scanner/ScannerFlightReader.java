package org.airlineApp.readers.scanner;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.FlightReader;
import org.airlineApp.readers.PassengerReader;

import java.util.Scanner;
@Data
@AllArgsConstructor
public class ScannerFlightReader implements FlightReader {
    private final Scanner scanner;
    private final PassengerReader passengerReader;

    @Override
    public Flight read() {
        System.out.println("DATOS DEL VUELO");
        System.out.println("NUMERO DEL VUELO:");
        int numberFlight = scanner.nextInt();
        scanner.nextLine();
        System.out.println("ORIGEN: ");
        String origin = scanner.nextLine();
        System.out.println("DESTINO: ");
        String destination = scanner.nextLine();
        System.out.println("Puerta de embarque: ");
        String boardingGate = scanner.nextLine();
        System.out.println("Nº de pasajeros: ");
        Passenger[] passengers = getPassengers();
        return new Flight(numberFlight, origin, destination, boardingGate, passengers);
    }

    private Passenger[] getPassengers() {
        int numbPassenger;
        do {
            numbPassenger = scanner.nextInt();
            scanner.nextLine();
        } while (numbPassenger <= 0);

        Passenger[] passengers = new Passenger[numbPassenger];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = passengerReader.read();
        }
        return passengers;
    }
}
