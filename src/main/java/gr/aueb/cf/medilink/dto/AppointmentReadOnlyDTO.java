package gr.aueb.cf.medilink.dto;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record AppointmentReadOnlyDTO(
        UUID uuid,

        LocalDate appointmentDate,

        LocalTime startTime,

        LocalTime endTime,

        AppointmentStatus status,

        TherapistReadOnlyDTO therapist,

        PatientReadOnlyDTO patient
) {}
