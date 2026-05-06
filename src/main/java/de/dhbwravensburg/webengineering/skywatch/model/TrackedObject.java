package de.dhbwravensburg.webengineering.skywatch.model;

import lombok.*;

@Getter
@Setter
public class TrackedObject {

    private Long id;
    private String name;
    private double estimatedDiameterKm;
    private boolean potentiallyHazardous;
    private String closeApproachDate;
    private double missDistanceKm;

    public TrackedObject() {}

    public TrackedObject(Long id, String name, double estimatedDiameterKm,
                         boolean potentiallyHazardous, String closeApproachDate,
                         double missDistanceKm) {
        this.id = id;
        this.name = name;
        this.estimatedDiameterKm = estimatedDiameterKm;
        this.potentiallyHazardous = potentiallyHazardous;
        this.closeApproachDate = closeApproachDate;
        this.missDistanceKm = missDistanceKm;
    }

}