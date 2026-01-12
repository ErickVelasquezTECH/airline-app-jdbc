package org.airlineApp.readers.random;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;
import org.airlineApp.readers.AirlineReader;
import org.airlineApp.readers.FlightReader;

import java.util.Random;

@AllArgsConstructor
public class RandomAirlineReader implements AirlineReader {

    private final Random random;
    private final FlightReader flightReader;

    private final static String[] NAMES={
            "AEROLINEA ESPAÑA", "AIRDUBAI", "EARLINE"
    };


    /* private String name;
    private Flight[] flights;
*/



    @Override
    public Airline read() {
        Flight[] flights=new Flight[random.nextInt(1,4)];
        for (int i = 0; i <flights.length ; i++) {
            flights[i]=flightReader.read();
        }
        return new Airline(
                NAMES[random.nextInt(NAMES.length)],
                flights
        );
    }
}
