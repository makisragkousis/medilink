package gr.aueb.cf.medilink.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TherapistUpdateDTO(
        @NotBlank
        @Size(min = 3, max = 20)
        String firstname,

        @NotBlank
        @Size(min = 3, max = 20)
        String lastname,

        @NotBlank
        @Pattern(regexp = "^\\d{9}$")
        String vat,

        @NotNull
        Long specialtyId,

        @NotNull
        Long cityId,

        @NotBlank
        @Pattern(regexp = "^\\d{10}$")
        String landline,

        @Pattern(regexp = "^(\\d{10})?$")
        String mobile,

        @NotNull
        @Valid
        AddressDTO address
) {}
