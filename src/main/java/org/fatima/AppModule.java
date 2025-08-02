package org.fatima;

import io.javalin.Javalin;
import org.fatima.routes.DocenteRoutes;

public class AppModule {
    public static void configure(Javalin app) {
        DocenteRoutes.applyRoutes(app);
    }
}
