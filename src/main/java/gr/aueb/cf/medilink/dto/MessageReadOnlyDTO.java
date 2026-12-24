package gr.aueb.cf.medilink.dto;

import java.util.UUID;

public record MessageReadOnlyDTO(
        UUID uuid,

        String content,

        boolean read,

        UserReadOnlyDTO sender,

        UserReadOnlyDTO receiver
) {}
