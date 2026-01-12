package org.airlineApp;

import org.airlineApp.apps.AirlineApp1;
import org.airlineApp.readers.random.RandomAirlineReader;
import org.airlineApp.readers.random.RandomFlightReader;
import org.airlineApp.readers.random.RandomPassengerReader;
import org.airlineApp.readers.scanner.ScannerAirlineReader;
import org.airlineApp.readers.scanner.ScannerFlightReader;
import org.airlineApp.readers.scanner.ScannerPassengerReader;

import java.util.Random;
import java.util.Scanner;

public class AirlineApp1Main {
    public static void main(String[] args) {
        var scanner= new Scanner(System.in);
        var random = new Random();
        var passengerReader = new RandomPassengerReader(random);
        var flightReader = new RandomFlightReader(random, passengerReader);
        var airlineReader = new RandomAirlineReader(random, flightReader);
        var airlineApp =new AirlineApp1(scanner, airlineReader);

        airlineApp.run();
    }
}
