package org.airlineApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class Flight {
    private Long id;
    private int numberFlight;
    private String origin;
    private String destination;
    private String boardingGate;
    private Map<Integer, Passenger> passengersBySeat;



    public Flight(int numberFlight, String origin, String destination, String boardingGate, Map<Integer, Passenger> passengersBySeat) {
        this(null, numberFlight, origin, destination, boardingGate, passengersBySeat);
    }

    public void showInfo() {
        System.out.println("- NUMERO DE VUELO: " + numberFlight + " ORIGEN: " + origin + "DESTINO: " + destination + " PUERTA DE EMBARQUE: " + boardingGate + " PASAJEROS: ");
        System.out.println("- ORIGEN: "+origin);
        System.out.println("- DESTINO: "+destination);
        System.out.println("- PUERTA DE EMBARQUE: "+boardingGate);
        System.out.println("- PASAJEROS: ");
        passengersBySeat.forEach((seat, passenger) ->
                System.out.printf("NOMBRE: %s APELLIDOS: %s (%s) ASIENTO: %d%n",
                        passenger.getName(), passenger.getSurname(), passenger.getNif(), seat));
    }

    public boolean hasPassenger(String nif) {
        return getPassengerSeat(nif) != null;
    }

    public Integer getPassengerSeat(String nif) {
        for (var entry : passengersBySeat.entrySet()) {
            if (entry.getValue().getNif().equalsIgnoreCase(nif)) {
                return entry.getKey();
            }
        }
        return null;
    }

    public boolean updateSeatNumber(String nif, int seatNumber) {
        Integer currentSeat = getPassengerSeat(nif);
        if (currentSeat == null || seatNumber <= 0) {
            return false;
        }
        if (currentSeat == seatNumber) {
            return true;
        }
        if (passengersBySeat.containsKey(seatNumber)) {
            return false;
        }
        Passenger passenger = passengersBySeat.remove(currentSeat);
        passengersBySeat.put(seatNumber, passenger);
        return true;
    }
}
