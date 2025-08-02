package org.alilopez;

import io.javalin.Javalin;
import io.javalin.plugin.bundled.CorsPluginConfig;
import org.alilopez.di.AppModule; // Importante: Asegúrate de que AppModule esté importado

public class Main {
    public static void main(String[] args) {

        // 1. Crea y configura el servidor Javalin
        Javalin app = Javalin.create(config -> {
            // Habilita CORS para que puedas llamar a la API desde cualquier página web
            config.bundledPlugins.enableCors(cors -> {
                cors.addRule(CorsPluginConfig.CorsRule::anyHost);
            });
        }).start(7000); // Inicia el servidor en el puerto 7000

        // 2. (Opcional) Una ruta de bienvenida para saber que el servidor funciona
        app.get("/", ctx -> ctx.result("API Funcionando Correctamente!"));

        // 3. REGISTRO DE RUTAS: Aquí es donde activas los endpoints
        //    Cada línea le dice a la aplicación que use las rutas que creamos.

        // Activa las rutas para Usuarios (si las tienes)
        AppModule.initUser().register(app);

        // Activa las rutas para Productos (GET /api/products, POST /api/products)
        // ESTA ES LA LÍNEA MÁS IMPORTANTE PARA TU EXAMEN DE PRODUCTOS
        AppModule.initProducts().register(app);

        // Activa las rutas para Categorías (que hicimos antes)
        AppModule.initCategorias().register(app);

        System.out.println("Servidor iniciado en http://localhost:7000");
    }
}