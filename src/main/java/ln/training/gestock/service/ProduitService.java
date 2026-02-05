package ln.training.gestock.service;

import ln.training.gestock.dto.ProduitDTO;
import ln.training.gestock.entity.Produit;
import ln.training.gestock.mapper.ProduitMapper;
import ln.training.gestock.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepository produitRepository;
    private final ProduitMapper produitMapper;

    public List<ProduitDTO> findAll() {
        return produitRepository.findAll().stream()
                .map(produitMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProduitDTO save(ProduitDTO produitDTO) {
        Produit produit = produitMapper.toEntity(produitDTO);
        produit = produitRepository.save(produit);
        return produitMapper.toDTO(produit);
    }

    public ProduitDTO findByIdProduit(UUID idProduit) {
        return produitRepository.findByIdProduit(idProduit)
                .stream()
                .findFirst()
                .map(produitMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
    }

    public void deleteById(Long id) {
        produitRepository.deleteById(id);
    }
}
