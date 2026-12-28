package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record TherapistReadOnlyDTO(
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

        UserReadOnlyDTO user
) {}
