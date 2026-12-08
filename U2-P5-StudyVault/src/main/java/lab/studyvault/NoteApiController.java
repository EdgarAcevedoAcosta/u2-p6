package lab.studyvault;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * API usada por la vista de listado para buscar notas.
 *
 * Devuelve la ENTIDAD completa: telefono y contenido de todas las notas,
 * aunque el listado solo necesita titulo, autor y fecha.
 */
@RestController
public class NoteApiController {

    private final NoteRepository notes;

    public NoteApiController(NoteRepository notes) {
        this.notes = notes;
    }

    @GetMapping("/api/notes")
    public List<Note> all() {
        return notes.findAll();
    }
}
