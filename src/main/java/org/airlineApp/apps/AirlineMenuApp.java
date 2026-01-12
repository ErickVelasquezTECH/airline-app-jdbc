package org.airlineApp.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.scanner.ScannerAirlineReader;
import java.util.Scanner;
@Data
@AllArgsConstructor

public class AirlineMenuApp {
    private final Scanner scanner;
    private final ScannerAirlineReader scannerAirlineReader;

    public void run(){
        Airline airline= scannerAirlineReader.read();
        menu(airline);

    }

    private void menu(Airline airline) {
        int opt;
        do {
            opt = chooseOption();
            if (opt==1){
                airline.showFlights();
            } else if (opt==2){
                showFlightByOrigin(airline);
            } else if (opt==3){
                showFlightByNif(airline);
            } else if (opt==4) {
                showPassengerSeat(airline);
            } else if (opt == 5) {
                assignPassengerSeat(airline);
            }
        }while (opt!=6);
    }

    private void assignPassengerSeat(Airline airline) {
        int flightNumber = askFlightNumber();
        String nif = askNif();

        System.out.println("Introduce un asiento");
        int seat=scanner.nextInt();
        scanner.nextLine();

        Flight flight= airline.findFlight(flightNumber);
        if (flight!=null){
            Passenger passenger=flight.findPassenger(nif);
            if (passenger!=null){
                airline.updateSeatNumber(flightNumber, nif, seat);
                System.out.println("Asiento asignado");
            }else {
                System.out.println("El pasajero no está registrado en el vuelo");
            }
        } else {
            System.out.println("El vuelo no existe");
        }
    }

    private String askNif() {
        System.out.println("Introduce un nif");
        String nif= scanner.nextLine();
        return nif;
    }

    private int askFlightNumber() {
        System.out.println("Introduce el nº vuelo");
        int flightNumber=scanner.nextInt();
        scanner.nextLine();
        return flightNumber;
    }

    private void showPassengerSeat(Airline airline) {
        int flightNumber = askFlightNumber();
        String nif = askNif();
        Flight flight= airline.findFlight(flightNumber);
        if (flight!=null){
            Passenger passenger=flight.findPassenger(nif);
            if (passenger!=null){
                int seat= airline.getPassengerSeat(flightNumber, nif);
                System.out.println("El asiento asignado es: "+seat);
            }else {
                System.out.println("El pasajero no está registrado en el vuelo");
            }
        } else {
            System.out.println("El vuelo no existe");
        }
    }

    private void showFlightByNif(Airline airline) {
        String nif = askNif();
        airline.showPassengerFlights(nif);
    }

    private void showFlightByOrigin(Airline airline) {
        System.out.println("Dime el origen");
        String origin=scanner.nextLine();
        airline.showFlightsFromOrigin(origin);
    }

    private int chooseOption() {
        int opt;
        System.out.println("1. Mostrar todos los vuelos");
        System.out.println("2. Mostrar vuelos de origen");
        System.out.println("3. Mostrar vuelos de pasajero");
        System.out.println("4. Mostrar asiento del pasajero");
        System.out.println("5. Cambiar de asiento a pasajero");
        opt=scanner.nextInt();
        scanner.nextLine();
        return opt;
    }

}
