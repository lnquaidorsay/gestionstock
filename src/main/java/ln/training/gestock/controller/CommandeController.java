package ln.training.gestock.controller;

import ln.training.gestock.dto.CommandeDTO;
import ln.training.gestock.dto.ProduitDTO;
import ln.training.gestock.enums.StatutCommande;
import ln.training.gestock.service.CommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
public class CommandeController {
    private final CommandeService commandeService;

    @GetMapping
    public ResponseEntity<List<CommandeDTO>> findAll() {
        return ResponseEntity.ok(commandeService.findAll());
    }

    @PostMapping
    public ResponseEntity<CommandeDTO> save(@RequestBody CommandeDTO commandeDTO) {
        return ResponseEntity.ok(commandeService.save(commandeDTO));
    }

    @GetMapping("/stock-bas")
    public ResponseEntity<List<ProduitDTO>> getProduitsStockBas() {
        return ResponseEntity.ok(commandeService.getProduitsStockBas());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<CommandeDTO>> findByStatut(@PathVariable StatutCommande statut) {
        return ResponseEntity.ok(commandeService.findByStatut(statut));
    }

    @GetMapping("/{idCommande}")
    public ResponseEntity<CommandeDTO> findByIdCommande(@PathVariable UUID idCommande) {
        return ResponseEntity.ok(commandeService.findByIdCommande(idCommande));
    }
}
