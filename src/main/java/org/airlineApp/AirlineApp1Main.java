package org.airlineApp;

import org.airlineApp.apps.AirlineApp1;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.FlightReader;
import org.airlineApp.readers.PassengerReader;

import java.util.Scanner;

public class AirlineApp1Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var passengerReader = new PassengerReader(scanner);
        var flightReader = new FlightReader(scanner, passengerReader);
        var airlineReader = new AirlineReader(scanner, flightReader);
        var airlineApp =new AirlineApp1(scanner, airlineReader);

        airlineApp.run();
    }
}
