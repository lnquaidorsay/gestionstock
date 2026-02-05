package ln.training.gestock.service;

import ln.training.gestock.dto.ClientDTO;
import ln.training.gestock.entity.Client;
import ln.training.gestock.mapper.ClientMapper;
import ln.training.gestock.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public List<ClientDTO> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ClientDTO save(ClientDTO clientDTO) {
        Client client = clientMapper.toEntity(clientDTO);
        client = clientRepository.save(client);
        return clientMapper.toDTO(client);
    }

    public ClientDTO findByIdClient(UUID idClient) {
        return clientRepository.findByIdClient(idClient)
                .stream()
                .findFirst()
                .map(clientMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
    }

    public void deleteById(Long id) {
        clientRepository.deleteById(id);
    }
}
