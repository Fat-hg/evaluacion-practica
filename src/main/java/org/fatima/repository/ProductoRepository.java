package org.fatima.repository;
import org.fatima.model.Producto;

import java.sql.*;
        import java.util.ArrayList;
import java.util.List;

public class ProductoRepository {
    private final Connection connection;

    public ProductoRepository(Connection connection) {
        this.connection = connection;
    }

    public List<Producto> getAll() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String query = "SELECT * FROM producto";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setDescripcion(rs.getString("descripcion"));
                p.setStock(rs.getInt("stock"));
                p.setPrecio(rs.getDouble("precio"));
                productos.add(p);
            }
        }
        return productos;
    }

    public void insert(Producto producto) throws SQLException {
        String sql = "INSERT INTO producto (nombre, descripcion, stock, precio) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setInt(3, producto.getStock());
            ps.setDouble(4, producto.getPrecio());
            ps.executeUpdate();
        }
    }
}

