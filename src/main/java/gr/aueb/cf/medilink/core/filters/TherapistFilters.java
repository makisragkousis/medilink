package gr.aueb.cf.medilink.core.filters;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class TherapistFilters {
    private UUID uuid;
    private String lastname;
    private String vat;
    private Long cityId;
    private Long specialtyId;
    private Double minRating;
    private Integer minReviews;
    private Boolean deleted;
}
