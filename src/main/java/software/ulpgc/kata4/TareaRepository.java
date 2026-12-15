package software.ulpgc.kata4;

import java.util.List;
import java.util.Optional;

public interface TareaRepository {
    List<Tarea> findAll();
    Optional<Tarea> findById(int id);
    Tarea add(String titulo, boolean hecha);
    Optional<Tarea> replace(int id, String titulo, boolean hecha);
}