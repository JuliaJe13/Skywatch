package de.dhbwravensburg.webengineering.skywatch.model.repository;

import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackedObjectRepository extends JpaRepository<TrackedObject, Long>{

    //find by hazardous == true
    List<TrackedObject> findByPotentiallyHazardous(boolean potentiallyHazardous);

    //search by name
    List<TrackedObject> findByNameContainingIgnoreCase(String name);
}
