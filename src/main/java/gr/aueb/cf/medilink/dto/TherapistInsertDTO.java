package gr.aueb.cf.medilink.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TherapistInsertDTO(
        @NotBlank
        @Email
        @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        String email,

        @NotBlank
        @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&+=]).{8,}$")
        String password,

        @NotBlank
        @Pattern(regexp = "^\\d{9}$")
        String vat,

        @NotBlank
        @Size(min = 3, max = 20)
        String firstname,

        @NotBlank
        @Size(min = 3, max = 20)
        String lastname,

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
