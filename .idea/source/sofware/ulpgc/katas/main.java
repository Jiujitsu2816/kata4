package sofware.ulpgc.katas;

import com.google.gson.*;
import io.javalin.Javalin;
import io.javalin.http.Context;
import java.util.Map;

public class main {
    static final Gson gson = new Gson();
    static final TareaService service = new TareaService();

    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7070);

        app.get("/tareas", ctx -> json(ctx, 200, service.listar()));

        app.get("/tareas/{id}", ctx -> service.buscar(id(ctx))
                .ifPresentOrElse(t -> json(ctx, 200, t),
                        () -> json(ctx, 404, Map.of("error", "Tarea no encontrada"))));

        app.post("/tareas", ctx -> {
            Tarea b = leer(ctx);
            json(ctx, 201, service.  crear(b.titulo(), b.hecha()));
        });

        app.put("/tareas/{id}", ctx -> {
            Tarea b = leer(ctx);
            service.reemplazar(id(ctx), b.titulo(), b.hecha())
                    .ifPresentOrElse(t -> json(ctx, 200, t),
                            () -> json(ctx, 404, Map.of("error", "Tarea no encontrada")));
        });

        app.exception(IllegalArgumentException.class,
                (e, ctx) -> json(ctx, 400, Map.of("error", e.getMessage())));
    }

    static void json(Context ctx, int status, Object body) {
        ctx.status(status).contentType("application/json").result(gson.toJson(body));
    }

    static int id(Context ctx) {
        try { return Integer.parseInt(ctx.pathParam("id")); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("El id debe ser un número"); }
    }

    static Tarea leer(Context ctx) {
        try {
            Tarea t = gson.fromJson(ctx.body(), Tarea.class);
            if (t == null) throw new IllegalArgumentException("Cuerpo vacío");
            return t;
        } catch (JsonSyntaxException e) {
            throw new IllegalArgumentException("JSON inválido");
        }
    }
}