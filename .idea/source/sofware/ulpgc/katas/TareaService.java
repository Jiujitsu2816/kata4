package sofware.ulpgc.katas;
import java.util.*;

public class TareaService {
    private final Map<Integer, Tarea> tareas =  new LinkedHashMap<>();
    private int siguienteId = 1;

    public List<Tarea> listar(){
        return new ArrayList<>(tareas.values());
    }

    public Optional<Tarea> buscar(int id) {
        return Optional.ofNullable(tareas.get(id));
    }

    private void validar(String titulo) {
        if(titulo == null || titulo.isBlank()) throw new IllegalArgumentException("El titulo es obligatorio");

    }

    public Tarea crear(String titulo, boolean hecha) {
        validar(titulo);
        Tarea t = new Tarea(siguienteId++, titulo, hecha);
        tareas.put(t.id(), t);
        return t;
    }

    public Optional<Tarea> reemplazar(int id, String titulo, boolean hecha){
        validar(titulo);
        if (!tareas.containsKey(id)) return Optional.empty();
        Tarea t = new Tarea(id, titulo, hecha);
        tareas.put(id, t);
        return  Optional.of(t);
    }


    public TareaService(){
        crear("Etudiar IS2", false);
    }




}