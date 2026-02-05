package ln.training.gestock.dto;

import ln.training.gestock.enums.Role;
import lombok.*;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtilisateurDTO {
    private Long id;
    private UUID idUtilisateur;
    private String username;
    private Role role;
}
