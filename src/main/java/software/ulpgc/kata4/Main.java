package software.ulpgc.kata4;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        TareaService service = new TareaService(new InMemoryTareaRepository());
        service.crear("Estudiar IS2", false);
        TareaController controller = new TareaController(service);

        Javalin app = Javalin.create();
        app.get("/tareas", controller::listar);
        app.get("/tareas/{id}", controller::buscar);
        app.post("/tareas", controller::crear);
        app.put("/tareas/{id}", controller::reemplazar);
        app.exception(IllegalArgumentException.class, controller::error);
        app.start(7070);
    }
}