package org.airlineApp.readers;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;

import java.util.Scanner;
@Data
@AllArgsConstructor
public class AirlineReader {
    private final Scanner scanner;
    private final FlightReader flightReader;



    public Airline read() {
        System.out.println("DATOS DE LA AEROLINEA");
        System.out.println("NOMBRE");
        String name = scanner.nextLine();
        System.out.println("Nº de vuelos");
        Flight[] flights = getFlights();
        return new Airline(name, flights);
    }

    private Flight[] getFlights() {
        int numbFlight;
        do {
            numbFlight = scanner.nextInt();
            scanner.nextLine();
        } while (numbFlight <= 0);
        Flight[] flights = new Flight[numbFlight];
        for (int i = 0; i < flights.length; i++) {
            flights[i] = flightReader.read();
        }
        return flights;
    }
}
