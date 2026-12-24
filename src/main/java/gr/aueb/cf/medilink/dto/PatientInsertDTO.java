package gr.aueb.cf.medilink.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PatientInsertDTO(
        @NotBlank
        @Pattern(regexp = "^\\d{11}$")
        String amka,

        @NotBlank
        @Size(min = 2, max = 20)
        String firstname,

        @NotBlank
        @Size(min = 2, max = 20)
        String lastname,

        @NotNull
        Long cityId,

        @NotNull
        @Valid
        AddressDTO address
) {}
