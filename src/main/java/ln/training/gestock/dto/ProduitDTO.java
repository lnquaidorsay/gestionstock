package ln.training.gestock.dto;

import ln.training.gestock.enums.CategorieProduit;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitDTO {
    private Long id;
    private UUID idProduit;
    private String nom;
    private CategorieProduit categorie;
    private BigDecimal prix;
    private Integer stockDisponible;
    private Integer seuilAlerte;
}
