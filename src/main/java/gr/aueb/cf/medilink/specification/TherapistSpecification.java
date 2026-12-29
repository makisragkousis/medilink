package gr.aueb.cf.medilink.specification;

import gr.aueb.cf.medilink.core.filters.TherapistFilters;
import gr.aueb.cf.medilink.models.Therapist;
import org.springframework.data.jpa.domain.Specification;

public class TherapistSpecification {

    public static Specification<Therapist> build(TherapistFilters filters) {
        if (filters == null) return isDeleted(false);

        return Specification.allOf(
            hasLastname(filters.getLastname()),
            hasCityId(filters.getCityId()),
            hasSpecialtyId(filters.getSpecialtyId()),
            isDeleted(filters.getDeleted()),
            hasMinRating(filters.getMinRating()),
            hasMinReviews(filters.getMinReviews())
        );
    }

    public static Specification<Therapist> hasLastname(String lastname) {
        return ((root, query, criteriaBuilder)
                -> lastname == null || lastname.isBlank()
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.like(criteriaBuilder.lower(root.get("lastname")), "%" + lastname.trim().toLowerCase() + "%"));
    }

    public static Specification<Therapist> hasCityId(Long cityId) {
        return ((root, query, criteriaBuilder)
                -> cityId == null || cityId <= 0
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.equal(root.get("city").get("id"), cityId));
    }

    public static Specification<Therapist> hasSpecialtyId(Long specialtyId) {
        return ((root, query, criteriaBuilder)
                -> specialtyId == null || specialtyId <= 0
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.equal(root.get("specialty").get("id"), specialtyId));
    }

    public static Specification<Therapist> isDeleted(Boolean deleted) {
        return (root, query, criteriaBuilder) ->
                deleted == null
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.equal(root.get("isDeleted"), deleted);
    }

    public static Specification<Therapist> hasMinRating(Double minRating) {
        return ((root, query, criteriaBuilder)
                -> minRating == null || minRating <= 0.0
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.greaterThanOrEqualTo(root.get("averageRating"), minRating));
    }

    public static Specification<Therapist> hasMinReviews(Integer minReviews) {
        return ((root, query, criteriaBuilder)
                -> minReviews == null || minReviews <= 0
                ? criteriaBuilder.conjunction()
                : criteriaBuilder.greaterThanOrEqualTo(root.get("reviewCount"), minReviews));
    }
}
