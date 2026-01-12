package org.airlineApp.readers.random;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.PassengerReader;

import java.util.Random;

@AllArgsConstructor
public class RandomPassengerReader implements PassengerReader {
    private final Random random;
    private final static String[] NAMES = {
            "ERICK", "PABLO", "VICTOR"
    };
    private final static String[] SURNAMES = {
            "VELASQUEZ", "LOPEZ", "LOWI"
    };

    @Override
    public Passenger read() {
        String nif = random.nextInt(1111111, 9999999) + "X";
        int seat = random.nextInt(1, 10);
        return new Passenger(
                nif,
                NAMES[random.nextInt(NAMES.length)],
                SURNAMES[random.nextInt(SURNAMES.length)],
                seat
        );
    }
}
