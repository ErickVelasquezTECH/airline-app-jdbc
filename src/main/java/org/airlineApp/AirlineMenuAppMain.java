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
        var random = new Random();
        var RandomPassengerReader = new RandomPassengerReader(random);
        var flightReader = new ScannerFlightReader(scanner, RandomPassengerReader);
        var airlineReader = new ScannerAirlineReader(scanner, flightReader);
        var airlineApp =new AirlineMenuApp(scanner, airlineReader);

        airlineApp.run();
    }
}
