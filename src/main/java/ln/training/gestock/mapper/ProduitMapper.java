package ln.training.gestock.mapper;

import ln.training.gestock.dto.ProduitDTO;
import ln.training.gestock.entity.Produit;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProduitMapper {
    ProduitDTO toDTO(Produit produit);
    Produit toEntity(ProduitDTO produitDTO);
    List<ProduitDTO> toDTOs(List<Produit> produits);
    List<Produit> toEntities(List<ProduitDTO> produitDTOs);
}
