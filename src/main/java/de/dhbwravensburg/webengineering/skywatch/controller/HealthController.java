package de.dhbwravensburg.webengineering.skywatch.controller;

import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "application", "Skywatch",
                "version", "0.1.0"
        );
    }
}
