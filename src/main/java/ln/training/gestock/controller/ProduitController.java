package ln.training.gestock.controller;

import ln.training.gestock.dto.ProduitDTO;
import ln.training.gestock.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @GetMapping
    public ResponseEntity<List<ProduitDTO>> findAll() {
        return ResponseEntity.ok(produitService.findAll());
    }

    @PostMapping
    public ResponseEntity<ProduitDTO> save(@RequestBody ProduitDTO produitDTO) {
        return ResponseEntity.ok(produitService.save(produitDTO));
    }

    @GetMapping("/{idProduit}")
    public ResponseEntity<ProduitDTO> findByIdProduit(@PathVariable UUID idProduit) {
        return ResponseEntity.ok(produitService.findByIdProduit(idProduit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        produitService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
