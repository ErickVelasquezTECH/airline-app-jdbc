package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Arrays;
import java.util.Objects;
@Data
@AllArgsConstructor
public class Airline {
    private String name;
    private Flight[] flights;


    public void showFlights() {
        System.out.println("NOMBRE DE LA AEROLINEA: " + name );
        System.out.println("VUELOS: ");
        for (Flight flight : flights) {
            flight.showInfo();
            System.out.println("-----------------------");
        }
    }

    public void showFlightsFromOrigin(String origin) {
        for (Flight flight : flights) {
            if (flight.getOrigin().equals(origin)) {
                flight.showInfo();
            }
        }
    }

    public Flight findFlight(int flightNumber) {
        for (Flight flight : flights) {
            if (flight.getNumberFlight() == flightNumber) {
                return flight;
            }
        }
        return null;
    }


    public void showPassengerFlights(String nif) {
        for (Flight flight : flights) {
            for (Passenger passenger : flight.getPassengers()) {
                if (passenger.getNif().equals(nif)) {
                    flight.showInfo();
                }
            }
        }
    }

    public Integer getPassengerSeat(int flightNumber, String nif) {
        for (Flight flight : flights) {
            if (flight.getNumberFlight() == flightNumber) {
                for (Passenger passenger : flight.getPassengers()) {
                    if (passenger.getNif().equals(nif)) {
                        return passenger.getSeat();
                    }
                }
            }
        }
        return null;
    }


    public void updateSeatNumber(int flightNumber, String nif, int seatNumber) {
        for (Flight flight : flights) {
            if (flight.getNumberFlight() == flightNumber) {
                for (Passenger passenger : flight.getPassengers()) {
                    if (passenger.getNif().equals(nif)) {
                        passenger.setSeat(seatNumber);
                        System.out.println("Asiento asignado");
                    } else {
                        System.out.println("ERROR");
                    }
                }
            } else {
                System.out.println("ERROR");
            }
        }
    }

}
