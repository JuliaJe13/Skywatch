package de.dhbwravensburg.webengineering.skywatch.controller;

import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tracked-objects")
public class TrackedObjectController {

    // Hardcoded data (wird in Session 5 und 6 durch echte Daten ersetzt)
    private final List<TrackedObject> trackedObjects = List.of(
        new TrackedObject(1L, "2024 YR4", 0.07, false, "2032-12-32", 3_200_000.0),
        new TrackedObject(2L, "2024 YR4", 0.07, false, "2029-03-13", 31_000.0),
        new TrackedObject(3L, "Bennu", 0.49, true, "2182-09-25", 750_000.0)
);

    @GetMapping
    public List<TrackedObject> getAll() {
        return trackedObjects;
    }
    @GetMapping("/{id}")
    public TrackedObject getById(@PathVariable Long id) {
        return trackedObjects.stream()
                .filter(obj -> obj.getId().equals(id))
                .findFirst()
                .orElse(null); // Session 7 durch Exception Handling ersetzt
    }
    @GetMapping("/hazardous")
    public List<TrackedObject> getHazardous() {
        return trackedObjects.stream()
                .filter(TrackedObject::isPotentiallyHazardous)
                .toList();
    }
    @GetMapping("/count")
    public int getCount() {
        return trackedObjects.size();
    }
}
