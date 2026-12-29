package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import gr.aueb.cf.medilink.models.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>, JpaSpecificationExecutor<Appointment> {

    @EntityGraph(attributePaths = {
            "therapist", "therapist.city", "therapist.specialty",
            "patient", "patient.city", "patient.user"
    })
    Optional<Appointment> findByUuid(UUID uuid);

    @EntityGraph(attributePaths = {
            "therapist", "therapist.city", "therapist.specialty",
            "patient", "patient.city", "patient.user"
    })
    Optional<Appointment> findByUuidAndDeletedFalse(UUID uuid);

    @Override
    @EntityGraph(attributePaths = {
            "therapist", "therapist.city", "therapist.specialty",
            "patient", "patient.city", "patient.user"
    })
    Page<Appointment> findAll(Specification<Appointment> spec, Pageable pageable);

    @Query("""
            SELECT COUNT(a) > 0
            FROM Appointment a
            WHERE a.therapist.uuid = :therapistUuid
              AND a.appointmentDate = :date
              AND a.deleted = false
              AND a.status IN :activeStatuses
              AND a.startTime < :endTime
              AND a.endTime > :startTime
            """)
    boolean existsOverlappingForTherapist(
            @Param("therapistUuid") UUID therapistUuid,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("activeStatuses") Collection<AppointmentStatus> activeStatuses
    );

    @Query("""
            SELECT COUNT(a) > 0
            FROM Appointment a
            WHERE a.therapist.uuid = :therapistUuid
              AND a.appointmentDate = :date
              AND a.deleted = false
              AND a.status IN :activeStatuses
              AND a.startTime < :endTime
              AND a.endTime > :startTime
              AND a.uuid <> :excludeUuid
            """)
    boolean existsOverlappingForTherapistExcludingUuid(
            @Param("therapistUuid") UUID therapistUuid,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("activeStatuses") Collection<AppointmentStatus> activeStatuses,
            @Param("excludeUuid") UUID excludeUuid
    );
}
