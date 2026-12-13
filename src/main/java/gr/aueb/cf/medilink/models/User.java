package gr.aueb.cf.medilink.models;

import gr.aueb.cf.medilink.core.enums.Role;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User extends AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid = UUID.randomUUID();

    @Column(name = "keycloak_id", unique = true, nullable = false, updatable = false)
    private String keycloakId;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @OneToOne(mappedBy = "user")
    @Setter(AccessLevel.PACKAGE)
    private Therapist therapist;

    @OneToOne(mappedBy = "user")
    @Setter(AccessLevel.PACKAGE)
    private Patient patient;

    public User(String email, String keycloakId, Role role) {
        this.email = email;
        this.keycloakId = keycloakId;
        this.role = role;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return Objects.equals(getEmail(), user.getEmail());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getEmail());
    }
}
