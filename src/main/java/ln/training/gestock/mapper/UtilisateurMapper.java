package ln.training.gestock.mapper;

import ln.training.gestock.dto.UtilisateurDTO;
import ln.training.gestock.entity.Utilisateur;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {
    UtilisateurDTO toDTO(Utilisateur utilisateur);
    Utilisateur toEntity(UtilisateurDTO utilisateurDTO);
    List<UtilisateurDTO> toDTOs(List<Utilisateur> utilisateurs);
    List<Utilisateur> toEntities(List<UtilisateurDTO> utilisateurDTOs);
}
