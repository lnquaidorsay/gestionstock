package ln.training.gestock.dto;

import ln.training.gestock.enums.StatutCommande;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommandeDTO {
    private Long id;
    private UUID idCommande;
    private LocalDateTime dateCreation;
    private StatutCommande statut;
    private ClientDTO client;
    private UtilisateurDTO vendeur;
    private List<LigneCommandeDTO> lignes;
    private BigDecimal total;
}
