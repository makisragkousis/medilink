package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.models.Therapist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface TherapistRepository extends JpaRepository<Therapist, Long>, JpaSpecificationExecutor<Therapist> {

    @EntityGraph(attributePaths = {"city", "specialty", "user"})
    Optional<Therapist> findByUuid(UUID uuid);

    @EntityGraph(attributePaths = {"city", "specialty"})
    Optional<Therapist> findByUuidAndDeletedFalse(UUID uuid);

    @EntityGraph(attributePaths = {"city", "specialty", "user"})
    Optional<Therapist> findByUserKeycloakIdAndDeletedFalse(String keycloakId);

    @Override
    @EntityGraph(attributePaths = {"city", "specialty"})
    Page<Therapist> findAll(Specification<Therapist> spec, Pageable pageable);

    boolean existsByVat(String vat);

    boolean existsByUuidAndDeletedFalse(UUID uuid);
}
