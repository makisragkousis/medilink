package gr.aueb.cf.medilink.core.filters;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PatientFilters {
    private String lastname;
    private String amka;
    private Boolean deleted;
}
