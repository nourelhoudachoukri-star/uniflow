package com.universite.gestion;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {
    private final EtudiantRepository repo;
    public EtudiantController(EtudiantRepository repo) { this.repo = repo; }

    @GetMapping public List<Etudiant> liste(@RequestParam(defaultValue = "") String nom,
                                            @RequestParam(defaultValue = "") String formation) { return repo.rechercher(nom, formation); }

    @GetMapping("/{id}") public Etudiant un(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Etudiant creer(@Valid @RequestBody Etudiant x) { x.id = null; return repo.save(x); }

    @PutMapping("/{id}")
    public Etudiant modifier(@PathVariable Long id, @Valid @RequestBody Etudiant x) { un(id); x.id = id; return repo.save(x); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) { repo.delete(un(id)); }
}