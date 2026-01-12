package org.airlineApp.readers.scanner;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.airlineApp.model.Passenger;
import org.airlineApp.readers.PassengerReader;

import java.util.Scanner;
@Data
@AllArgsConstructor
public class ScannerPassengerReader implements PassengerReader {
    private final Scanner scanner;

    @Override
    public Passenger read() {
        System.out.println("DATOS DEL PASAJERO");
        System.out.println("NIF");
        String nif = scanner.nextLine();
        System.out.println("Nombre");
        String name = scanner.nextLine();
        System.out.println("Apellidos");
        String surname = scanner.nextLine();
        System.out.println("Asiento");
        int seat = scanner.nextInt();
        scanner.nextLine();

        return new Passenger(nif, name, surname, seat);
    }
}
