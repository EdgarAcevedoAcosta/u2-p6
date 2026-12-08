package lab.studyvault;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

/** Interfaz web de la boveda. */
@Controller
public class NoteController {

    private static final Logger log = LoggerFactory.getLogger(NoteController.class);

    private final NoteRepository notes;

    public NoteController(NoteRepository notes) {
        this.notes = notes;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("notes", notes.findAll());
        return "index";
    }

    @GetMapping("/notes/new")
    public String form() {
        return "form";
    }

    @PostMapping("/notes")
    public String create(@RequestParam String title,
                         @RequestParam String ownerName,
                         @RequestParam String ownerPhone,
                         @RequestParam String body) {
        Note saved = notes.save(new Note(title, ownerName, ownerPhone, body));
        // Registro "para depurar": escribe la nota completa, datos sensibles incluidos.
        log.info("Nota creada: {}", saved);
        return "redirect:/notes/" + saved.getId();
    }

    @GetMapping("/notes/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Note note = notes.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "No existe la nota " + id));
        model.addAttribute("note", note);
        return "detail";
    }
}
