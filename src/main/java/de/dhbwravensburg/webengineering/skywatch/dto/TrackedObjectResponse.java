package de.dhbwravensburg.webengineering.skywatch.dto;

public record TrackedObjectResponse(
        Long id,
        String name,
        double estimatedDiameterKm,
        boolean potentiallyHazardous,
        String closeApproachDate,
        double missDistanceKm
) {}
