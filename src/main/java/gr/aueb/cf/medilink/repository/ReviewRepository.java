package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.models.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @EntityGraph(attributePaths = {"therapist", "patient"})
    Optional<Review> findByUuid(UUID uuid);

    @EntityGraph(attributePaths = {"therapist", "patient"})
    Optional<Review> findByUuidAndDeletedFalse(UUID uuid);

    @EntityGraph(attributePaths = {"therapist", "patient"})
    Page<Review> findAllByTherapistUuidAndDeletedFalse(UUID therapistUuid, Pageable pageable);

    @EntityGraph(attributePaths = {"therapist", "patient"})
    Page<Review> findAllByPatientUuidAndDeletedFalse(UUID patientUuid, Pageable pageable);

    boolean existsByTherapistUuidAndPatientUuidAndDeletedFalse(UUID therapistUuid, UUID patientUuid);

    @Query("""
            SELECT AVG(r.rating)
            FROM Review r
            WHERE r.therapist.uuid = :therapistUuid
              AND r.deleted = false
            """)
    Optional<Double> findAverageRatingByTherapistUuid(@Param("therapistUuid") UUID therapistUuid);

    long countByTherapistUuidAndDeletedFalse(UUID therapistUuid);
}
