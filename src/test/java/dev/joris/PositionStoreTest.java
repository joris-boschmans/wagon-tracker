package dev.joris;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class PositionStoreTest {

    private final PositionStore positionStore = new PositionStore();

    @Test
    void tellsWhetherTheReportWasStored() {
        assertTrue(positionStore.save(reportedAt("2026-12-22T09:00:00Z")));
        assertFalse(positionStore.save(reportedAt("2026-12-22T08:00:00Z")));
    }

    @Test
    void ignoresASecondReportWithTheSameTime() {
        assertTrue(positionStore.save(reportedAt("2026-12-22T09:00:00Z")));
        assertFalse(positionStore.save(reportedAt("2026-12-22T09:00:00Z")));
    }

    private static WagonPosition reportedAt(String timestamp) {
        return new WagonPosition("W-1", 61.78, 3.62, Instant.parse(timestamp));
    }

}