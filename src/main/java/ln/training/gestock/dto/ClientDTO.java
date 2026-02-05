package ln.training.gestock.dto;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDTO {
    private Long id;
    private UUID idClient;
    private String nom;
    private String email;
    private String telephone;
    private String adresse;
}
