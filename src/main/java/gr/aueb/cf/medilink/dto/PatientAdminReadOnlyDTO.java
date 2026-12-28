package gr.aueb.cf.medilink.dto;

import java.time.Instant;
import java.util.UUID;

public record PatientAdminReadOnlyDTO(
        UUID uuid,

        String amka,

        String firstname,

        String lastname,

        CityReadOnlyDTO city,

        AddressDTO address,

        UserReadOnlyDTO user,

        boolean isDeleted,

        Instant createdAt,

        Instant updatedAt,

        Instant deletedAt
) {}
