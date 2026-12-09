package org.airlineApp.dao;


import org.airlineApp.model.Airline;
import org.airlineApp.model.Passenger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcAirlineDao implements AirlineDao {
    private String bdatos, usuario, contrasena;

    public JdbcAirlineDao(String bdatos, String usuario, String contrasena) {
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
    public Airline buscarPorId(Long id) {
        String sql = "SELECT * FROM airline WHERE id= ?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            ps.setLong(1, id);
            Airline airline = null;
            while (rs.next()) {
                airline = tablaObject(rs);
            }
            return airline;

        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al buscar por ID", e);
        }


    }

    private Airline tablaObject(ResultSet rs) throws SQLException {
        return new Airline(
                rs.getLong("id"),
                rs.getString("name")

        );
    }


    @Override
    public List<Airline> buscarTodos() {
        String sql = "SELECT * FROM airline";
        List<Airline> airlines = new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                airlines.add(tablaObject(rs));
            }
            return airlines;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }

    @Override
    public Long guardar(Airline airline) {
        String sql = "INSERT INTO airline(name) VALUES (?)";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1,airline.getName());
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
    public void actualizar(Airline airline) {
        String sql = "UPDATE airline SET name=? WHERE id=?";
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, airline.getName());
            ps.setLong(2, airline.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar en la base de datos", e);
        }

    }

    @Override
    public void eliminarPorId(Long id) {
        String sql = "DELETE FROM airline WHERE id=?";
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
