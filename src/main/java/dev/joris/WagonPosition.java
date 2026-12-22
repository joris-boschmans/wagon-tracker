package dev.joris;

import java.time.Instant;

public record WagonPosition(
        String wagonId,
        double latitude,
        double longitude,
        Instant recordedAt
) {
}
