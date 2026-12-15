package software.ulpgc.kata4;

import org.junit.jupiter.api.Test;
import sofware.ulpgc.kata4.Tarea;
import sofware.ulpgc.kata4.TareaService;

import static org.junit.jupiter.api.Assertions.*;

class TareaServiceTest {
    private final TareaService service = new TareaService(new InMemoryTareaRepository());

    @Test void creaUnaTarea() {
        Tarea t = service.crear("Kata 4", false);
        assertEquals("Kata 4", t.titulo());
        assertEquals(1, t.id());
    }

    @Test void listaLaTareaCreada() {
        service.crear("Kata 4", false);
        assertEquals(1, service.listar().size());
    }

    @Test void rechazaTituloVacio() {
        assertThrows(IllegalArgumentException.class, () -> service.crear(" ", false));
    }

    @Test void reemplazaUnaExistente() {
        int id = service.crear("Kata 4", false).id();
        assertEquals(new Tarea(id, "Kata 4 v2", true), service.reemplazar(id, "Kata 4 v2", true).orElseThrow());
    }

    @Test void noReemplazaInexistente() {
        assertTrue(service.reemplazar(99, "x", true).isEmpty());
    }
}