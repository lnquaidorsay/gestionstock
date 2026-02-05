package ln.training.gestock.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client extends BaseEntity {

    //private UUID idClient = UUID.randomUUID();
    @Column(name = "id_client", unique = true, updatable = false, nullable = false)
    private UUID idClient;

    @Column(nullable = false, length = 120)
    private String nom;

    @Column(length = 160)
    private String email;

    @Column(length = 30)
    private String telephone;

    @Column(length = 255)
    private String adresse;

    @PrePersist
    void prePersist() {
        if (this.idClient == null) {
            this.idClient = UUID.randomUUID();
        }
    }
}
