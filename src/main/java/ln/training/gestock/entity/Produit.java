package ln.training.gestock.entity;

import jakarta.persistence.*;
import ln.training.gestock.enums.CategorieProduit;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produit extends BaseEntity {

    @Column(name = "id_produit", unique = true, updatable = false, nullable = false)
    private UUID idProduit;


    @Column(nullable = false, length = 30)
    private String nom;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CategorieProduit categorie;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal prix;

    @Column(nullable = false)
    private Integer stockDisponible;

    @Column(nullable = false)
    private Integer seuilAlerte = 10;

    @PrePersist
    void prePersist() {
        if (this.idProduit == null) {
            this.idProduit = UUID.randomUUID();
        }
    }
}
