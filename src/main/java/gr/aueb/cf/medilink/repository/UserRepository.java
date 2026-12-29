package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUuid(UUID uuid);

    Optional<User> findByUuidAndDeletedFalse(UUID uuid);

    Optional<User> findByKeycloakIdAndDeletedFalse(String keycloakId);

    boolean existsByEmail(String email);

    boolean existsByKeycloakId(String keycloakId);
}
