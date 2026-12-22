package dev.joris;

import java.time.Instant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record WagonPosition(
        @NotBlank String wagonId,
        double latitude,
        double longitude,
        @NotNull Instant recordedAt
) {
}
