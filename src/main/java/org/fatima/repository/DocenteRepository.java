package org.fatima.repository;

import org.fatima.db.ConexionDB;
import org.fatima.model.Docente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocenteRepository {

    public static List<Docente> getAll() {
        List<Docente> docentes = new ArrayList<>();
        Connection connection = ConexionDB.getConnection();
        if (connection == null) return docentes;

        try {
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM docentes");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Docente d = new Docente();
                d.id = rs.getInt("id");
                d.nombre = rs.getString("nombre");
                d.apellido = rs.getString("apellido");
                d.edad = rs.getInt("edad");
                d.materia = rs.getString("materia");
                docentes.add(d);
            }

            rs.close();
            stmt.close();
            connection.close();
        } catch (SQLException e) {
            System.out.println("Error al obtener docentes: " + e.getMessage());
        }

        return docentes;
    }

    public static void insert(Docente d) {
        Connection connection = ConexionDB.getConnection();
        if (connection == null) return;

        try {
            PreparedStatement stmt = connection.prepareStatement("INSERT INTO docentes (nombre, apellido, edad, materia) VALUES (?, ?, ?, ?)");
            stmt.setString(1, d.nombre);
            stmt.setString(2, d.apellido);
            stmt.setInt(3, d.edad);
            stmt.setString(4, d.materia);
            stmt.executeUpdate();

            stmt.close();
            connection.close();
        } catch (SQLException e) {
            System.out.println("Error al insertar docente: " + e.getMessage());
        }
    }
}
