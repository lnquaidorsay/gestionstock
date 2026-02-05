package ln.training.gestock.mapper;

import ln.training.gestock.dto.CommandeDTO;
import ln.training.gestock.entity.Commande;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, UtilisateurMapper.class, LigneCommandeMapper.class})
public interface CommandeMapper {
    @Mapping(source = "client", target = "client")
    @Mapping(source = "vendeur", target = "vendeur")
    @Mapping(source = "lignes", target = "lignes")
    CommandeDTO toDTO(Commande commande);

    @Mapping(source = "client", target = "client")
    @Mapping(source = "vendeur", target = "vendeur")
    @Mapping(source = "lignes", target = "lignes")
    Commande toEntity(CommandeDTO commandeDTO);

    List<CommandeDTO> toDTOs(List<Commande> commandes);

    List<Commande> toEntities(List<CommandeDTO> commandeDTOs);
}
