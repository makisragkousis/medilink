package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record PatientSummaryDTO(
        UUID uuid,
        String firstname,
        String lastname
) {}
