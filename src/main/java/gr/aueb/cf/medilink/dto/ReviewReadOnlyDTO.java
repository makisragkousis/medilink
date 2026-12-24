package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record ReviewReadOnlyDTO(
        UUID uuid,

        Integer rating,

        String comment,

        UUID therapistUuid,

        PatientReadOnlyDTO patient
) {}
