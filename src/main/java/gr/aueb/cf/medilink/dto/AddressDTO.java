package gr.aueb.cf.medilink.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AddressDTO(
        @NotBlank
        String street,

        @NotBlank
        String streetNumber,

        @NotBlank
        @Pattern(regexp = "^\\d{5}$")
        String zipCode
) {}
