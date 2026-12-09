package org.airlineApp;

import org.airlineApp.dao.JdbcFlightDao;
import org.airlineApp.dao.JdbcPassengerDao;
import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;

import java.util.List;
import java.util.Scanner;

public class AirlineMenuAppMain {
    public static void main(String[] args) {
        String dbatos="jdbc:mysql://localhost:3306/airline";
        String usuario="airline";
        String contrasena="airline";

        List<Passenger> passengers=new JdbcPassengerDao(dbatos, usuario, contrasena).buscarTodosByIDFlight(2L);

        passengers.forEach(
                System.out::println
        );

    }
}
