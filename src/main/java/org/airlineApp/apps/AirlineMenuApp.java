package org.airlineApp.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.AirlineReader;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class AirlineMenuApp {
    private final Scanner scanner;
    private final AirlineReader airlineReader;

    public void run(){
        Airline airline=airlineReader.read();
        int opt;
        do {
            System.out.println("1. Mostrar todos los vuelos");
            System.out.println("2. Mostrar vuelos de origen");
            System.out.println("3. Mostrar vuelos de pasajero");
            System.out.println("4. Mostrar asiento del pasajero");
            System.out.println("5. Cambiar de asiento a pasajero");
            opt=scanner.nextInt();
            scanner.nextLine();
            if (opt==1){
                airline.showFlights();
            } else if (opt==2){
                System.out.println("Dime el origen");
                String origin=scanner.nextLine();
                airline.showFlightsFromOrigin(origin);
            } else if (opt==3){
                System.out.println("Introduce un nif");
                String nif= scanner.nextLine();
                airline.showPassengerFlights(nif);
            } else if (opt==4) {
                System.out.println("Introduce el nº vuelo");
                int flightNumber=scanner.nextInt();
                scanner.nextLine();
                System.out.println("Introduce el nif");
                String nif= scanner.nextLine();
                Flight flight=airline.findFlight(flightNumber);
                if (flight!=null){
                    Passenger passenger=flight.findPassenger(nif);
                    if (passenger!=null){
                        airline.getPassengerSeat(flightNumber, nif);
                    }else {
                        System.out.println("El pasajero no está registrado en el vuelo");
                    }
                } else {
                    System.out.println("El vuelo no existe");
                }
            } else if (opt == 5) {
                System.out.println("Introduce el nº vuelo");
                int flightNumber=scanner.nextInt();
                scanner.nextLine();
                System.out.println("Introduce el nif");
                String nif= scanner.nextLine();
                System.out.println("Introduce un asiento");
                Integer seat=scanner.nextInt();
                scanner.nextLine();
                Flight flight=airline.findFlight(flightNumber);
                if (flight!=null){
                    Passenger passenger=flight.findPassenger(nif);
                    if (passenger!=null){
                        airline.updateSeatNumber(flightNumber, nif, seat);
                    }else {
                        System.out.println("El pasajero no está registrado en el vuelo");
                    }
                } else {
                    System.out.println("El vuelo no existe");
                }
            }


        }while (opt!=6);

    }

}
