package gr.aueb.cf.medilink.dto;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import jakarta.validation.constraints.NotNull;

public record AppointmentStatusUpdateDTO(
        @NotNull
        AppointmentStatus status
) {}
