package org.airlineApp.dao;


import org.airlineApp.model.Passenger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcPassengerDao implements PassengerDao {
    private String bdatos, usuario, contrasena;

    public JdbcPassengerDao(String bdatos, String usuario, String contrasena) {
        this.bdatos = bdatos;
        this.usuario = usuario;
        this.contrasena = contrasena;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encuentra el driver JDBC", e);
        }
    }

    @Override
    public Passenger buscarPorId(Long id) {
        String sql = "SELECT id, nif, name, surname FROM passenger WHERE id= ?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            ps.setLong(1, id);
            Passenger passenger = null;
            while (rs.next()) {
                passenger = tablaObject(rs);
            }
            return passenger;

        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al buscar por ID", e);
        }


    }

    private Passenger tablaObject(ResultSet rs) throws SQLException {
        return new Passenger(
                rs.getLong("id"),
                rs.getString("nif"),
                rs.getString("name"),
                rs.getString("surname")

        );
    }


    @Override
    public List<Passenger> buscarTodos() {
        String sql = "SELECT id, nif, name, surname FROM passenger";
        List<Passenger> passengers = new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                passengers.add(tablaObject(rs));
            }
            return passengers;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }

    @Override
    public List<Passenger> buscarTodosByIDFlight(Long flightID) {
        String sql = "SELECT * FROM passenger INNER JOIN flight_passenger" +
                " ON passenger_id = passenger.id WHERE flight_id = ?";
        List<Passenger> passengers = new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setLong(1, flightID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                passengers.add(tablaObject(rs));
            }
            return passengers;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }




    @Override
    public Long guardar(Passenger passenger) {
        String sql = "INSERT INTO passenger(nif, name, surname) VALUES (?,?,?)";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, passenger.getNif());
            ps.setString(2, passenger.getName());
            ps.setString(3, passenger.getSurname());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getLong(1);
                }
                throw new RuntimeException("No se devolvi la clave generada");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error en la base de datos al guardar", e);
        }
    }

    @Override
    public void actualizar(Passenger passenger) {
        String sql = "UPDATE passenger SET nif=?, name=?, surname=? WHERE id=?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, passenger.getNif());
            ps.setString(2, passenger.getName());
            ps.setString(3, passenger.getSurname());
            ps.setLong(4, passenger.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar en la base de datos", e);
        }

    }

    @Override
    public void eliminarPorId(Long id) {
        String sql = "DELETE FROM passenger WHERE id=?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al eliminar", e);
        }

    }
}
