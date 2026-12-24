package gr.aueb.cf.medilink.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record AppointmentInsertDTO(
        @NotNull
        UUID therapistUuid,

        @NotNull
        @FutureOrPresent
        LocalDate appointmentDate,

        @NotNull
        LocalTime startTime,

        @NotNull
        LocalTime endTime
) {}
