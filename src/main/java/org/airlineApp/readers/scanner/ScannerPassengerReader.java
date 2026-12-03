package org.airlineApp.readers.scanner;

import lombok.AllArgsConstructor;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.PassengerReader;

import java.util.Scanner;

@AllArgsConstructor
public class ScannerPassengerReader implements PassengerReader {
    private final Scanner scanner;

    @Override
    public Passenger read() {
        System.out.println("DATOS DEL PASAJERO");
        System.out.println("NIF");
        String nif = scanner.nextLine().strip();
        System.out.println("Nombre");
        String name = scanner.nextLine().strip();
        System.out.println("Apellidos");
        String surname = scanner.nextLine().strip();
        return new Passenger(nif, name, surname);
    }
}
