package ln.training.gestock.repository;

import ln.training.gestock.entity.Produit;
import ln.training.gestock.enums.CategorieProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProduitRepository extends JpaRepository<Produit, Long>, JpaSpecificationExecutor<Produit> {
    List<Produit> findByNomContainingIgnoreCase(String nom);
    List<Produit> findByCategorie(CategorieProduit categorie);
    List<Produit> findByStockDisponibleLessThan(Integer stockDisponible);
    @Query("SELECT p FROM Produit p WHERE p.idProduit = :idProduit")
    Optional<Produit> findByIdProduit(@Param("idProduit") UUID idProduit);
}
