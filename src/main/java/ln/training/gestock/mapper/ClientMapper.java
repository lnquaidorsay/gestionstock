package ln.training.gestock.mapper;

import ln.training.gestock.dto.ClientDTO;
import ln.training.gestock.entity.Client;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toDTO(Client client);
    Client toEntity(ClientDTO clientDTO);
    List<ClientDTO> toDTOs(List<Client> clients);
    List<Client> toEntities(List<ClientDTO> clientDTOs);
}
