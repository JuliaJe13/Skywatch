package de.dhbwravensburg.webengineering.skywatch.model;

import de.dhbwravensburg.webengineering.skywatch.dto.TrackedObjectRequest;
import lombok.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class TrackedObject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double estimatedDiameterKm;
    private boolean potentiallyHazardous;
    private String closeApproachDate;
    private double missDistanceKm;
}