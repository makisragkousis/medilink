package gr.aueb.cf.medilink.specification;

import gr.aueb.cf.medilink.core.filters.PatientFilters;
import gr.aueb.cf.medilink.models.Patient;
import org.springframework.data.jpa.domain.Specification;

public class PatientSpecification {

    public static Specification<Patient> build(PatientFilters filters) {
        if (filters == null) return isDeleted(false);

        return Specification.allOf(
                hasLastname(filters.getLastname()),
                hasAmka(filters.getAmka()),
                isDeleted(filters.getDeleted())
        );
    }

    public static Specification<Patient> hasLastname(String lastname) {
        return (root, query, criteriaBuilder) ->
                lastname == null || lastname.isBlank()
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastname")),
                        "%" + lastname.trim().toLowerCase() + "%"
                );
    }

    public static Specification<Patient> hasAmka(String amka) {
        return (root, query, criteriaBuilder) ->
                amka == null || amka.isBlank()
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("amka"), amka.trim());
    }

    public static Specification<Patient> isDeleted(Boolean deleted) {
        return (root, query, criteriaBuilder) ->
                deleted == null
                        ? criteriaBuilder.conjunction()
                        : criteriaBuilder.equal(root.get("isDeleted"), deleted);
    }
}
