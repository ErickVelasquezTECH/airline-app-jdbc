package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Airline {
    private Long id;
    private String name;
    private Flight[] flights;


    public Airline(String name, Flight[] flights) {
        this(null, name, flights);
    }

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
            if (flight.hasPassenger(nif)) {
                flight.showInfo();
            }
        }
    }

    public Integer getPassengerSeat(int flightNumber, String nif) {
        Flight flight = findFlight(flightNumber);
        return flight == null ? null : flight.getPassengerSeat(nif);
    }

    public boolean updateSeatNumber(int flightNumber, String nif, int seatNumber) {
        Flight flight = findFlight(flightNumber);
        return flight != null && flight.updateSeatNumber(nif, seatNumber);
    }
}
