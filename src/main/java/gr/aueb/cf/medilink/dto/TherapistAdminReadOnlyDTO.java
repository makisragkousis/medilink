package gr.aueb.cf.medilink.dto;

import java.time.Instant;
import java.util.UUID;

public record TherapistAdminReadOnlyDTO(
        UUID uuid,

        String vat,

        String firstname,

        String lastname,

        SpecialtyReadOnlyDTO specialty,

        CityReadOnlyDTO city,

        AddressDTO address,

        String profileImageFilename,

        String landline,

        String mobile,

        Double averageRating,

        Integer reviewCount,

        UserReadOnlyDTO user,

        boolean isDeleted,

        Instant createdAt,

        Instant updatedAt,

        Instant deletedAt
) {}
