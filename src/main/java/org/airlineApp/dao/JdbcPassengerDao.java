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
        List<Passenger> passengers=new ArrayList<>();
        try (
                Connection con = DriverManager.getConnection(bdatos, usuario, contrasena);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()){
                passengers.add(tablaObject(rs));
            }
            return passengers;
        } catch (Exception e) {
            throw new RuntimeException("Error en la base de datos al listar", e);
        }
    }

    @Override
    public Long guardar(Passenger passenger) {
        return 0L;
    }

    @Override
    public void actualizar(Passenger passenger) {

    }

    @Override
    public void eliminarPorId(Long id) {

    }
}
