package dev.joris;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PositionStore {

    private final ConcurrentMap<String, WagonPosition> latestByWagon = new ConcurrentHashMap<>();

    public boolean save(WagonPosition position) {
        WagonPosition latestWagonPosition = latestByWagon.merge(
                position.wagonId(),
                position,
                (known, reported) -> reported.recordedAt().isAfter(known.recordedAt()) ? reported : known);
        return latestWagonPosition == position;
    }

    public Optional<WagonPosition> findLatest(String wagonId) {
        return Optional.ofNullable(latestByWagon.get(wagonId));
    }

}
