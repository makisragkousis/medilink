package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record DocumentReadOnlyDTO(
        UUID uuid,

        String filename,

        String contentType,

        String extension,

        Long fileSize,

        UUID patientUuid,

        UserReadOnlyDTO uploadedBy
) {}
