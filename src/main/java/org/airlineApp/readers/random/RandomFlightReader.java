package org.airlineApp.readers.random;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.FlightReader;
import org.airlineApp.readers.PassengerReader;

import java.util.Random;

@AllArgsConstructor
public class RandomFlightReader implements FlightReader {
    private final Random random;
    private final PassengerReader passengerReader;

    private final static String[] ORIGINS = {
            "ESPAÑA", "PERU", "SUIZA"
    };
    private final static String[] DESTINATIONS = {
            "VENEZUELA", "AFRICA", "CANADA"
    };

    @Override
    public Flight read() {
        int numberFlight = random.nextInt(1111, 99999);
        String boardingGate = "A" + random.nextInt(111, 999);
        Passenger[] passengers = new Passenger[random.nextInt(1,4)];
        for (int i = 0; i < passengers.length; i++) {
            passengers[i] = passengerReader.read();
        }
        return new Flight(
                numberFlight,
                ORIGINS[random.nextInt(ORIGINS.length)],
                DESTINATIONS[random.nextInt(DESTINATIONS.length)],
                boardingGate,
                passengers
        );
    }
}
