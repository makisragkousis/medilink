package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record PatientReadOnlyDTO(
        UUID uuid,

        String amka,

        String firstname,

        String lastname,

        CityReadOnlyDTO city,

        AddressDTO address,

        UserReadOnlyDTO user
) {}
