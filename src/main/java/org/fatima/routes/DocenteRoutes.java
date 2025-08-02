package org.fatima.routes;

import io.javalin.Javalin;
import org.fatima.model.Docente;
import org.fatima.repository.DocenteRepository;

import java.util.List;

public class DocenteRoutes {
    public static void applyRoutes(Javalin app) {
        app.get("/docentes", ctx -> {
            List<Docente> lista = DocenteRepository.getAll();
            ctx.json(lista);
        });

        app.post("/docentes", ctx -> {
            Docente d = ctx.bodyAsClass(Docente.class);
            DocenteRepository.insert(d);
            ctx.status(201).result("Docente agregado");
        });
    }
}
