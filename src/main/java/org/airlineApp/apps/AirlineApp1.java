package org.airlineApp.apps;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.scanner.ScannerAirlineReader;

import java.util.Scanner;
@Data
@AllArgsConstructor
public class AirlineApp1 implements App {
    private final Scanner scanner;
    private final AirlineReader airlineReader;

    @Override
    public void run() {
        Airline airline = airlineReader.read();
        System.out.println(airline.toString());

        /* System.out.println("INTRODUCE EL NUMERO DE VUELO");
        int numberFlight = scanner.nextInt();
        scanner.nextLine();

        Flight flight1 = airline.findFlight(numberFlight);

        if (flight1 != null) {

            System.out.println("INTRODUCE EL NIF DEL PASAJERO");
            String nif1 = scanner.nextLine();

            Passenger passenger1 = flight1.findPassenger(nif1);

            if (passenger1 != null) {
                passenger1.showInfo();
                System.out.println("INTRODUCE EL ASIENTO");
                int seat = scanner.nextInt();
                scanner.nextLine();
                airline.updateSeatNumber(numberFlight, nif1, seat);
            } else {
                System.out.println("ERROR EL PASAJERO NO EXISTE EN ESTE VUELO");
            }
        } else {
            System.out.println("ERROR EL VUELVO NO EXISTE");
        }*/
    }


}
