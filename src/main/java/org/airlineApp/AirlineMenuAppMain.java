package org.airlineApp;

import org.airlineApp.apps.AirlineApp1;
import org.airlineApp.apps.AirlineMenuApp;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.FlightReader;
import org.airlineApp.readers.PassengerReader;

import java.util.Scanner;

public class AirlineMenuAppMain {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var passengerReader = new PassengerReader(scanner);
        var flightReader = new FlightReader(scanner, passengerReader);
        var airlineReader = new AirlineReader(scanner, flightReader);
        var airlineApp =new AirlineMenuApp(scanner, airlineReader);

        airlineApp.run();
    }
}
