package org.airlineApp.readers.scanner;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.FlightReader;

import java.util.Scanner;

@AllArgsConstructor
public class ScannerAirlineReader implements AirlineReader {
    private final Scanner scanner;
    private final FlightReader flightReader;


    @Override
    public Airline read() {
        System.out.println("DATOS DE LA AEROLINEA");
        System.out.println("NOMBRE");
        String name = scanner.nextLine().strip();
        Flight[] flights = getFlights();
        return new Airline(name, flights);
    }

    private Flight[] getFlights() {
        int flightCount = ScannerFlightReader.readInt(scanner, "Nº de vuelos", 0);
        Flight[] flights = new Flight[flightCount];
        for (int i = 0; i < flights.length; i++) {
            flights[i] = flightReader.read();
        }
        return flights;
    }
}
