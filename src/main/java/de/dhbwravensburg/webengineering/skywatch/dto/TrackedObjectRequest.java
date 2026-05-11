package de.dhbwravensburg.webengineering.skywatch.dto;

public record TrackedObjectRequest (
    String name,
    double estimatedDiameterKm,
    boolean potentiallyHazardous,
    String closeApproachDate,
    double missDistanceKm
) {}
