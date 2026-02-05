package ln.training.gestock.controller;

import ln.training.gestock.dto.UtilisateurDTO;
import ln.training.gestock.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {
    private final UtilisateurService utilisateurService;

    @GetMapping
    public ResponseEntity<List<UtilisateurDTO>> findAll() {
        return ResponseEntity.ok(utilisateurService.findAll());
    }

    @PostMapping
    public ResponseEntity<UtilisateurDTO> save(@RequestBody UtilisateurDTO utilisateurDTO) {
        return ResponseEntity.ok(utilisateurService.save(utilisateurDTO));
    }

    @GetMapping("/{idUtilisateur}")
    public ResponseEntity<UtilisateurDTO> findByIdUtilisateur(@PathVariable UUID idUtilisateur) {
        return ResponseEntity.ok(utilisateurService.findByIdUtilisateur(idUtilisateur));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        utilisateurService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
