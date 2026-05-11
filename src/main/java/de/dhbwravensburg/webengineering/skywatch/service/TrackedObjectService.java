package de.dhbwravensburg.webengineering.skywatch.service;

import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import de.dhbwravensburg.webengineering.skywatch.model.repository.TrackedObjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrackedObjectService {

    private final TrackedObjectRepository repository;

    public TrackedObjectService(TrackedObjectRepository repository) {
        this.repository = repository;
    }

    public List<TrackedObject> findAll() {
        return this.repository.findAll();
    }

    public Optional<TrackedObject> findById(Long id) {
        return this.repository.findById(id);
    }

    public TrackedObject create(TrackedObject entity) {
        return repository.save(entity);
    }

    public Optional<TrackedObject> update(Long id, TrackedObject updated) {
        return repository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setEstimatedDiameterKm(updated.getEstimatedDiameterKm());
            existing.setPotentiallyHazardous(updated.isPotentiallyHazardous());
            existing.setCloseApproachDate(updated.getCloseApproachDate());
            existing.setMissDistanceKm(updated.getMissDistanceKm());
            return repository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    public List<TrackedObject> findHazardous() {
        return repository.findByPotentiallyHazardous(true);
    }
}
