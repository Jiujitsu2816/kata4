package software.ulpgc.kata4;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.javalin.http.Context;

import java.util.Map;

public class TareaController {
    private static final Map<String, String> NO_ENCONTRADA = Map.of("error", "Tarea no encontrada");
    private final TareaService service;
    private final Gson gson = new GsonBuilder().disableHtmlEscaping().create();

    public TareaController(TareaService service) {
        this.service = service;
    }

    public void listar(Context ctx) {
        json(ctx, 200, service.listar());
    }

    public void buscar(Context ctx) {
        service.buscar(id(ctx)).ifPresentOrElse(
                t -> json(ctx, 200, t),
                () -> json(ctx, 404, NO_ENCONTRADA));
    }

    public void crear(Context ctx) {
        TareaRequest r = leer(ctx);
        json(ctx, 201, service.crear(r.titulo(), r.hecha()));
    }

    public void reemplazar(Context ctx) {
        TareaRequest r = leer(ctx);
        service.reemplazar(id(ctx), r.titulo(), r.hecha()).ifPresentOrElse(
                t -> json(ctx, 200, t),
                () -> json(ctx, 404, NO_ENCONTRADA));
    }

    public void error(IllegalArgumentException e, Context ctx) {
        json(ctx, 400, Map.of("error", e.getMessage()));
    }

    private void json(Context ctx, int status, Object body) {
        ctx.status(status).contentType("application/json").result(gson.toJson(body));
    }

    private int id(Context ctx) {
        try { return Integer.parseInt(ctx.pathParam("id")); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("El id debe ser un número"); }
    }

    private TareaRequest leer(Context ctx) {
        if (ctx.body().isBlank()) throw new IllegalArgumentException("Cuerpo vacío");
        JsonObject o;
        try { o = JsonParser.parseString(ctx.body()).getAsJsonObject(); }
        catch (RuntimeException e) { throw new IllegalArgumentException("JSON inválido"); }
        if (!o.has("titulo") || !o.get("titulo").isJsonPrimitive() || !o.getAsJsonPrimitive("titulo").isString())
            throw new IllegalArgumentException("El titulo es obligatorio");
        if (!o.has("hecha") || !o.get("hecha").isJsonPrimitive() || !o.getAsJsonPrimitive("hecha").isBoolean())
            throw new IllegalArgumentException("'hecha' debe ser true o false");
        return gson.fromJson(o, TareaRequest.class);
    }
}