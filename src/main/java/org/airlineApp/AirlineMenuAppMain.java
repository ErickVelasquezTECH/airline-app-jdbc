package org.airlineApp;

import org.airlineApp.apps.AirlineMenuApp;
import org.airlineApp.readers.random.RandomPassengerReader;
import org.airlineApp.readers.scanner.ScannerAirlineReader;
import org.airlineApp.readers.scanner.ScannerFlightReader;
import org.airlineApp.readers.scanner.ScannerPassengerReader;

import java.util.Random;
import java.util.Scanner;

public class AirlineMenuAppMain {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var passengerReader = new ScannerPassengerReader(scanner);
        var flightReader = new ScannerFlightReader(scanner, passengerReader);
        var airlineReader = new ScannerAirlineReader(scanner, flightReader);
        var airlineApp =new AirlineMenuApp(scanner, airlineReader);

        airlineApp.run();
    }
}
