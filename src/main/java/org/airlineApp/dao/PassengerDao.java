package org.airlineApp.dao;

import org.airlineApp.model.Passenger;

import java.util.List;

public interface PassengerDao {
    Passenger buscarPorId(Long id);
    List<Passenger> buscarTodos();
    List<Passenger> buscarTodosByIDFlight(Long id);
    Long guardar(Passenger passenger);
    void actualizar(Passenger passenger);
    void eliminarPorId(Long id);
}
