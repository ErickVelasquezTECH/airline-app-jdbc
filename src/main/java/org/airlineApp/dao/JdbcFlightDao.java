package org.airlineApp.dao;


import org.airlineApp.model.Flight;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcFlightDao implements FlightDao {
    private String bdatos, usuario, contrasena;

    public JdbcFlightDao(String bdatos, String usuario, String contrasena) {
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
    public Flight buscarPorId(Long id) {
        String sql = "SELECT * FROM flight WHERE id= ?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            ps.setLong(1, id);
            Flight flight = null;
            while (rs.next()) {
                flight = tablaObject(rs);
            }
            return flight;

        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al buscar por ID", e);
        }
    }

    private Flight tablaObject(ResultSet rs) throws SQLException {
        return new Flight(
                rs.getLong("id"),
                rs.getLong("airline_id"),
                rs.getLong("number_flight"),
                rs.getString("origin"),
                rs.getString("destination"),
                rs.getString("boarding_gate")
        );
    }

    @Override
    public List<Flight> buscarTodosVuelos() {
        String sql = "SELECT * FROM flight";
        List<Flight> flights = new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                flights.add(tablaObject(rs));
            }
            return flights;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }
    @Override
    public List<Flight> buscarTodosVuelosbyIDAirline(Long airlineID) {
        String sql = "SELECT * FROM flight WHERE airline_id=? ";
        List<Flight> flights = new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setLong(1, airlineID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                flights.add(tablaObject(rs));
            }
            return flights;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }

    @Override
    public Long guardar(Flight flight) {
        String sql = "INSERT INTO flight" +
                "(airline_id, number_flight, origin, destination, boarding_gate)" +
                " VALUES (?,?,?,?,?)";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setLong(1,flight.getAirlineId());
            ps.setLong(2, flight.getNumberFlight());
            ps.setString(3, flight.getOrigin());
            ps.setString(4, flight.getDestination());
            ps.setString(5, flight.getBoardingGate());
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
    public void actualizar(Flight flight) {
        String sql = "UPDATE flight SET number_flight=?, origin=?, destination=?, boarding_gate=? WHERE id=?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setLong(1, flight.getNumberFlight());
            ps.setString(2, flight.getOrigin());
            ps.setString(3, flight.getDestination());
            ps.setString(4, flight.getBoardingGate());
            ps.setLong(5,flight.getId());
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar en la base de datos", e);
        }

    }

    @Override
    public void eliminarPorId(Long id) {
        String sql = "DELETE FROM flight WHERE id=?";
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
