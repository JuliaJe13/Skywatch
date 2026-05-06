package de.dhbwravensburg.webengineering.skywatch.model;

public record HealthStatus(
        String status,
        String name,
        String version
) {
}
