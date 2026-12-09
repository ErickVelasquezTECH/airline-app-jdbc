package org.airlineApp.dao;

import org.airlineApp.model.Airline;
import org.airlineApp.model.Flight;

import java.util.List;

public interface AirlineDao {
    Airline buscarPorId(Long id);
    List<Airline> buscarTodos();
    Long guardar(Airline airline);
    void actualizar(Airline airline);
    void eliminarPorId(Long id);
}
