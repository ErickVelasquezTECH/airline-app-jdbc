package org.airlineApp.dao;

import org.airlineApp.model.Flight;
import org.airlineApp.model.Passenger;

import java.util.List;

public interface FlightDao {
    Flight buscarPorId(Long id);
    List<Flight> buscarTodosVuelos();
    List<Flight> buscarTodosVuelosbyIDAirline(Long airlineID);
    Long guardar(Flight flight);
    void actualizar(Flight flight);
    void eliminarPorId(Long id);
}
