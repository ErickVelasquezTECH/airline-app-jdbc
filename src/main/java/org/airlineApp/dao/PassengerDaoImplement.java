package org.airlineApp.dao;

import org.airlineApp.model.Passenger;

import java.sql.*;
import java.util.List;

public class PassengerDaoImplement implements PassengerDao {
    private final String bdatos = "jdbc:mysql://localhost:3306/airline";
    private final String usuario = "root";
    private final String contrasena = "Sandia4you";

    @Override
    public Passenger buscarPorId(Long id) {
        try (Connection connection = DriverManager.getConnection(bdatos, usuario, contrasena);
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT * FROM passenger WHERE idPassenger= ?"))
        {
            statement.setLong(1,id);
            ResultSet resultSet=statement.executeQuery();
            return new Passenger(
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getInt(5));

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Passenger> buscarTodos() {
        return List.of();
    }

    @Override
    public Long guardar(Passenger passenger) {
        try (Connection connection = DriverManager.getConnection(bdatos, usuario, contrasena);
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO passenger  "))
        {
            statement.setLong(1,id);
            ResultSet resultSet=statement.executeQuery();
            return new Passenger(
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getInt(5));

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actualizar(Passenger passenger) {

    }

    @Override
    public void eliminarPorId(Long id) {

    }
}
