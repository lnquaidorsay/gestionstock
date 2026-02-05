package ln.training.gestock.mapper;

import ln.training.gestock.dto.LigneCommandeDTO;
import ln.training.gestock.entity.LigneCommande;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring", uses = {ProduitMapper.class})
public interface LigneCommandeMapper {
    @Mapping(source = "produit", target = "produit")
    LigneCommandeDTO toDTO(LigneCommande ligneCommande);

    @Mapping(source = "produit", target = "produit")
    LigneCommande toEntity(LigneCommandeDTO ligneCommandeDTO);

    List<LigneCommandeDTO> toDTOs(List<LigneCommande> lignesCommande);

    List<LigneCommande> toEntities(List<LigneCommandeDTO> lignesCommandeDTO);
}
