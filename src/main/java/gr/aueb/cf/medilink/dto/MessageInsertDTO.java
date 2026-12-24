package gr.aueb.cf.medilink.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record MessageInsertDTO(
        @NotNull
        UUID receiverUuid,

        @NotBlank
        @Size(max = 2000)
        String content
) {}
