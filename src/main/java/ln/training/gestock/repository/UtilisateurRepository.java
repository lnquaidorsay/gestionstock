package ln.training.gestock.repository;

import ln.training.gestock.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByUsername(String username);
    @Query("SELECT u FROM Utilisateur u WHERE u.idUtilisateur = :idUtilisateur")
    Optional<Utilisateur> findByIdUtilisateur(@Param("idUtilisateur") UUID idUtilisateur);
}
