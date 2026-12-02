package org.airlineApp.dao;

import org.airlineApp.model.Passenger;

import java.util.List;

public interface PassengerDao {
    Passenger buscarPorId(Long id);
    List<Passenger> buscarTodos();
    Long guardar(Passenger passenger);
    void actualizar(Passenger passenger);
    void eliminarPorId(Long id);
}
