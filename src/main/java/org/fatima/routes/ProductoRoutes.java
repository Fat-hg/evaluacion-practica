package org.fatima.routes;
import io.javalin.Javalin;
import org.fatima.model.Producto;
import org.fatima.repository.ProductoRepository;

import java.sql.Connection;
import java.util.List;

public class ProductoRoutes {
    private final ProductoRepository repo;

    public ProductoRoutes(Connection connection) {
        this.repo = new ProductoRepository(connection);
    }

    public void register(Javalin app) {
        app.get("/productos", ctx -> {
            List<Producto> productos = repo.getAll();
            ctx.json(productos);
        });

        app.post("/productos", ctx -> {
            Producto producto = ctx.bodyAsClass(Producto.class);
            repo.insert(producto);
            ctx.status(201).result("Producto creado");
        });
    }
}

