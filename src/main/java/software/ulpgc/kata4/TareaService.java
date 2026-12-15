package software.ulpgc.kata4;

import java.util.List;
import java.util.Optional;

public class TareaService {
    private final TareaRepository repository;

    public TareaService(TareaRepository repository) {
        this.repository = repository;
    }

    public List<Tarea> listar() {
        return repository.findAll();
    }

    public Optional<Tarea> buscar(int id) {
        return repository.findById(id);
    }

    public Tarea crear(String titulo, boolean hecha) {
        validar(titulo);
        return repository.add(titulo, hecha);
    }

    public Optional<Tarea> reemplazar(int id, String titulo, boolean hecha) {
        validar(titulo);
        return repository.replace(id, titulo, hecha);
    }

    private void validar(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("El titulo es obligatorio");
    }
}