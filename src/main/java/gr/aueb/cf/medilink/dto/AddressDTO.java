package gr.aueb.cf.medilink.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AddressDTO(
        @NotBlank(message = "Street is required.")
        String street,

        @NotBlank(message = "Street number is required.")
        String streetNumber,

        @NotBlank(message = "Zip code is required.")
        @Pattern(regexp = "^\\d{5}$")
        String zipCode
) {}
