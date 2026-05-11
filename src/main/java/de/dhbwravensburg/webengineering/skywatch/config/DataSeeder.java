package de.dhbwravensburg.webengineering.skywatch.config;

import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import de.dhbwravensburg.webengineering.skywatch.model.repository.TrackedObjectRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedTrackedObjects(TrackedObjectRepository repository) {

        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new TrackedObject(null, "2024 YR4", 0.07, false,
                    "2032-12-22", 3_200_000.0));
            repository.save(new TrackedObject(null, "99942 Apophis", 0.37, true,
                    "2029-04-13", 31_000.0));
            repository.save(new TrackedObject(null, "Bennu", 0.49, true,
                    "2182-09-25", 750_000.0));
        };
    }
}
