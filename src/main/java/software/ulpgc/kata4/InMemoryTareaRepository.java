package software.ulpgc.kata4;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryTareaRepository implements TareaRepository {
    private final ConcurrentHashMap<Integer, Tarea> tareas = new ConcurrentHashMap<>();
    private final AtomicInteger siguienteId = new AtomicInteger(1);

    @Override
    public List<Tarea> findAll() {
        return tareas.values().stream().sorted(Comparator.comparingInt(Tarea::id)).toList();
    }

    @Override
    public Optional<Tarea> findById(int id) {
        return Optional.ofNullable(tareas.get(id));
    }

    @Override
    public Tarea add(String titulo, boolean hecha) {
        Tarea t = new Tarea(siguienteId.getAndIncrement(), titulo, hecha);
        tareas.put(t.id(), t);
        return t;
    }

    @Override
    public Optional<Tarea> replace(int id, String titulo, boolean hecha) {
        return Optional.ofNullable(tareas.computeIfPresent(id, (k, old) -> new Tarea(id, titulo, hecha)));
    }
}