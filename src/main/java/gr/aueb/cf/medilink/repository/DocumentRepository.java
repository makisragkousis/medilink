package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import gr.aueb.cf.medilink.models.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    @EntityGraph(attributePaths = {"patient", "uploadedBy"})
    Optional<Document> findByUuid(UUID uuid);

    @EntityGraph(attributePaths = {"patient", "uploadedBy"})
    Optional<Document> findByUuidAndDeletedFalse(UUID uuid);

    @EntityGraph(attributePaths = {"patient", "uploadedBy"})
    Page<Document> findAllByPatientUuidAndDeletedFalse(UUID patientUuid, Pageable pageable);

    @EntityGraph(attributePaths = {"patient", "uploadedBy"})
    Page<Document> findAllByPatientUuid(UUID patientUuid, Pageable pageable);

    boolean existsByTherapistUserKeycloakIdAndPatientUuidAndStatusInAndDeletedFalse(
            String keycloakId,
            UUID patientUuid,
            Collection<AppointmentStatus> statuses
    );
}
