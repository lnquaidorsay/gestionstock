package ln.training.gestock.service;

import ln.training.gestock.dto.CommandeDTO;
import ln.training.gestock.dto.ProduitDTO;
import ln.training.gestock.entity.Commande;
import ln.training.gestock.entity.LigneCommande;
import ln.training.gestock.entity.Produit;
import ln.training.gestock.enums.StatutCommande;
import ln.training.gestock.exceptions.StockInsuffisantException;
import ln.training.gestock.mapper.CommandeMapper;
import ln.training.gestock.mapper.ProduitMapper;
import ln.training.gestock.repository.CommandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommandeService {
    private final CommandeRepository commandeRepository;
    private final CommandeMapper commandeMapper;
    private final ProduitService produitService;
    private final ProduitMapper produitMapper;

    public List<CommandeDTO> findAll() {
        return commandeRepository.findAll().stream()
                .map(commandeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CommandeDTO save(CommandeDTO commandeDTO) {
        Commande commande = commandeMapper.toEntity(commandeDTO);
        commande.getLignes().forEach(ligne -> {
            Produit produit = ligne.getProduit();
            if (produit.getStockDisponible() < ligne.getQuantite()) {
                throw new StockInsuffisantException("Stock insuffisant pour le produit: " + produit.getNom());
            }
            produit.setStockDisponible(produit.getStockDisponible() - ligne.getQuantite());
            produitService.save(produitMapper.toDTO(produit));
        });
        commande = commandeRepository.save(commande);
        return commandeMapper.toDTO(commande);
    }

    public List<ProduitDTO> getProduitsStockBas() {
        return produitService.findAll().stream()
                .filter(p -> p.getStockDisponible() <= p.getSeuilAlerte())
                .collect(Collectors.toList());
    }

    public List<CommandeDTO> findByStatut(StatutCommande statut) {
        return commandeRepository.findByStatut(statut).stream()
                .map(commandeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CommandeDTO findByIdCommande(UUID idCommande) {
        return commandeRepository.findByIdCommande(idCommande)
                .stream()
                .findFirst()
                .map(commandeMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
    }
}
