package gr.aueb.cf.medilink.dto;

import gr.aueb.cf.medilink.core.enums.Role;

import java.util.UUID;

public record UserReadOnlyDTO(
        UUID uuid,

        String email,

        Role role
) {}
