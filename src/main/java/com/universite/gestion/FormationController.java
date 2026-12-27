package com.universite.gestion;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/formations")
public class FormationController {
    private final FormationRepository repo;
    public FormationController(FormationRepository repo) { this.repo = repo; }

    @GetMapping public List<Formation> liste() { return repo.findAll(); }

    @GetMapping("/{id}") public Formation un(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Formation creer(@Valid @RequestBody Formation x) { x.id = null; return repo.save(x); }

    @PutMapping("/{id}")
    public Formation modifier(@PathVariable Long id, @Valid @RequestBody Formation x) { un(id); x.id = id; return repo.save(x); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) { repo.delete(un(id)); }
}
