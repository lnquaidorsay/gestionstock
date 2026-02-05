package ln.training.gestock.repository;

import ln.training.gestock.entity.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {
    List<LigneCommande> findByCommandeIdCommande(UUID idCommande);
    @Query("SELECT lc FROM LigneCommande lc WHERE lc.produit.idProduit = :idProduit")
    List<LigneCommande> findByProduitIdProduit(@Param("idProduit") UUID idProduit);
}
