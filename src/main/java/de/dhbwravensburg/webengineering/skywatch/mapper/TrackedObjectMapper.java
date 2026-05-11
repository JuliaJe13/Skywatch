package de.dhbwravensburg.webengineering.skywatch.mapper;

import de.dhbwravensburg.webengineering.skywatch.dto.TrackedObjectRequest;
import de.dhbwravensburg.webengineering.skywatch.dto.TrackedObjectResponse;
import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;

public final class TrackedObjectMapper {

    private TrackedObjectMapper() {}

    public static TrackedObject toEntity(Long id, TrackedObjectRequest request) {
        return new TrackedObject(
                id,
            request.name(),
            request.estimatedDiameterKm(),
            request.potentiallyHazardous(),
            request.closeApproachDate(),
            request.missDistanceKm()
            );
    }
    public static TrackedObjectResponse toResponse(TrackedObject entity) {
        return new TrackedObjectResponse(
                entity.getId(),
                entity.getName(),
                entity.getEstimatedDiameterKm(),
                entity.isPotentiallyHazardous(),
                entity.getCloseApproachDate(),
                entity.getMissDistanceKm()
        );
    }
}
