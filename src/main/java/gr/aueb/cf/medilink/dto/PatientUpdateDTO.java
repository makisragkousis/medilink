package gr.aueb.cf.medilink.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PatientUpdateDTO(
        @NotBlank
        @Size(min = 3, max = 20)
        String firstname,

        @NotBlank
        @Size(min = 3, max = 20)
        String lastname,

        @NotNull
        Long cityId,

        @NotNull
        @Valid
        AddressDTO address
) {}
