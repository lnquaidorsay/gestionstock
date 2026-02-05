package ln.training.gestock.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LigneCommande extends BaseEntity {

    private UUID idLigneCommande = UUID.randomUUID();

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id", nullable = false)
    private Produit produit;

    @Column(nullable = false)
    private Integer quantite;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prixUnitaire;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalLigne;


    @PrePersist
    void prePersist() {
        if (this.idLigneCommande == null) {
            this.idLigneCommande = UUID.randomUUID();
        }
        if (this.prixUnitaire != null && this.quantite != null) {
            this.totalLigne = this.prixUnitaire.multiply(new BigDecimal(this.quantite));
        }
    }
}
