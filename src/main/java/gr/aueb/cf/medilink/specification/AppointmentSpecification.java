package gr.aueb.cf.medilink.specification;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import gr.aueb.cf.medilink.core.filters.AppointmentFilters;
import gr.aueb.cf.medilink.models.Appointment;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.UUID;

public class AppointmentSpecification {

    public static Specification<Appointment> build(AppointmentFilters filters) {
        if (filters == null) return isDeleted(false);

        return Specification.allOf(
                hasStatus(filters.getStatus()),
                fromDate(filters.getFromDate()),
                toDate(filters.getToDate()),
                hasTherapistUuid(filters.getTherapistUuid()),
                hasPatientUuid(filters.getPatientUuid()),
                isDeleted(filters.getDeleted())
        );
    }

    public static Specification<Appointment> hasStatus(AppointmentStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Appointment> fromDate(LocalDate fromDate) {
        return (root, query, criteriaBuilder) ->
                fromDate == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.greaterThanOrEqualTo(root.get("appointmentDate"), fromDate);
    }

    public static Specification<Appointment> toDate(LocalDate toDate) {
        return (root, query, criteriaBuilder) ->
                toDate == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.lessThanOrEqualTo(root.get("appointmentDate"), toDate);
    }

    public static Specification<Appointment> hasTherapistUuid(UUID therapistUuid) {
        return (root, query, criteriaBuilder) ->
                therapistUuid == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("therapist").get("uuid"), therapistUuid);
    }

    public static Specification<Appointment> hasPatientUuid(UUID patientUuid) {
        return (root, query, criteriaBuilder) ->
                patientUuid == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("patient").get("uuid"), patientUuid);
    }

    public static Specification<Appointment> isDeleted(Boolean deleted) {
        return (root, query, criteriaBuilder) ->
                deleted == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("isDeleted"), deleted);
    }
}
