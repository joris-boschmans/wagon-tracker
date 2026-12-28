package dev.joris;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PositionStore {

    private final ConcurrentMap<String, WagonPosition> latestByWagon = new ConcurrentHashMap<>();

    public void save(WagonPosition position) {
        WagonPosition known = latestByWagon.get(position.wagonId());
        if (known == null || position.recordedAt().isBefore(known.recordedAt())) {
            latestByWagon.put(position.wagonId(), position);
        }
    }

    public Optional<WagonPosition> findLatest(String wagonId) {
        return Optional.ofNullable(latestByWagon.get(wagonId));
    }

}
