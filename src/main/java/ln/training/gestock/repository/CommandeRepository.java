package ln.training.gestock.repository;

import ln.training.gestock.entity.Commande;
import ln.training.gestock.enums.StatutCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CommandeRepository extends JpaRepository<Commande, Long>, JpaSpecificationExecutor<Commande> {
    List<Commande> findByClientNomContainingIgnoreCase(String nomClient);
    List<Commande> findByStatut(StatutCommande statut);
    @Query("SELECT c FROM Commande c WHERE c.idCommande = :idCommande")
    Optional<Commande> findByIdCommande(@Param("idCommande") UUID idCommande);
}
