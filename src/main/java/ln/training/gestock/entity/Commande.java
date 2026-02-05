package ln.training.gestock.entity;

import jakarta.persistence.*;
import ln.training.gestock.enums.StatutCommande;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande extends BaseEntity {

    //private UUID idCommande = UUID.randomUUID();
    @Column(name = "id_commande", unique = true, updatable = false, nullable = false)
    private UUID idCommande;

    @Column(nullable = false)
    private LocalDateTime dateCreation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutCommande statut;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "vendeur_id", nullable = false)
    private Utilisateur vendeur;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<LigneCommande> lignes = new ArrayList<>();

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal total;

    @PrePersist
    void prePersistCommande() {
        if (this.dateCreation == null) {
            this.dateCreation = LocalDateTime.now();
        }
        if (this.statut == null) {
            this.statut = StatutCommande.EN_ATTENTE;
        }
        if (this.lignes != null) {
            this.total = this.lignes.stream()
                    .map(ligne -> ligne.getTotalLigne())
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        if (this.idCommande == null) {
            this.idCommande = UUID.randomUUID();
        }
    }

}
