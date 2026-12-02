package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Arrays;
import java.util.Objects;
@Data
@AllArgsConstructor
public class Flight {
    private int numberFlight;
    private String origin;
    private String destination;
    private String boardingGate;
    private Passenger[] passengers;



    public void showInfo() {
        System.out.println("- NUMERO DE VUELO: " + numberFlight + " ORIGEN: " + origin + "DESTINO: " + destination + " PUERTA DE EMBARQUE: " + boardingGate + " PASAJEROS: ");
        System.out.println("- ORIGEN: "+origin);
        System.out.println("- DESTINO: "+destination);
        System.out.println("- PUERTA DE EMBARQUE: "+boardingGate);
        System.out.println("- PASAJEROS: ");
        for (Passenger passenger : passengers) {
            System.out.println(passenger);
        }

    }

    public boolean hasPassenger(String nif) {
        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return true;
            }
        }
        return false;
    }

    public Passenger findPassenger(String nif) {
        for (Passenger passenger : passengers) {
            if (passenger.getNif().equals(nif)) {
                return passenger;
            }
        }
        return null;
    }

}
