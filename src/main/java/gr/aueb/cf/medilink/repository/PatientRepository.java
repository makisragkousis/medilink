package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.models.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {

    @EntityGraph(attributePaths = {"city", "user"})
    Optional<Patient> findByUuid(UUID uuid);

    @EntityGraph(attributePaths = {"city", "user"})
    Optional<Patient> findByUuidAndDeletedFalse(UUID uuid);

    @EntityGraph(attributePaths = {"city", "user"})
    Optional<Patient> findByUserKeycloakIdAndDeletedFalse(String keycloakId);

    @Override
    @EntityGraph(attributePaths = {"city", "user"})
    Page<Patient> findAll(Specification<Patient> spec, Pageable pageable);

    boolean existsByAmka(String amka);

    boolean existsByUuidAndDeletedFalse(UUID uuid);
}
