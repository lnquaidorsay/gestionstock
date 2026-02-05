package ln.training.gestock.repository;

import ln.training.gestock.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    List<Client> findByNomContainingIgnoreCase(String nom);
    List<Client> findByEmailContainingIgnoreCase(String email);
    @Query("SELECT c FROM Client c WHERE c.idClient = :idClient")
    Optional<Client> findByIdClient(@Param("idClient") UUID idClient);
}
