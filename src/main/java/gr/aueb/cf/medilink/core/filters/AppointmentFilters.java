package gr.aueb.cf.medilink.core.filters;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AppointmentFilters {
    private AppointmentStatus status;
    private LocalDate fromDate;
    private LocalDate toDate;
    private UUID therapistUuid;
    private UUID patientUuid;
    private Boolean deleted;
}
