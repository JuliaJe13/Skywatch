package de.dhbwravensburg.webengineering.skywatch.controller;

import de.dhbwravensburg.webengineering.skywatch.dto.TrackedObjectRequest;
import de.dhbwravensburg.webengineering.skywatch.dto.TrackedObjectResponse;
import de.dhbwravensburg.webengineering.skywatch.mapper.TrackedObjectMapper;
import de.dhbwravensburg.webengineering.skywatch.model.TrackedObject;
import de.dhbwravensburg.webengineering.skywatch.service.TrackedObjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tracked-objects")
public class TrackedObjectController {

    private final TrackedObjectService service;

    public TrackedObjectController(TrackedObjectService service) {
        this.service = service;
    }

    @GetMapping
    public List<TrackedObjectResponse> getAll() {
        return service.findAll().stream()
                .map(TrackedObjectMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrackedObjectResponse> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(TrackedObjectMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
        }

        @GetMapping("/hazardous")
        public List<TrackedObjectResponse> getHazardous() {
            return this.service.findHazardous()
                    .stream().map(TrackedObjectMapper::toResponse)
                    .toList();
        }

        @PostMapping
        public ResponseEntity<TrackedObjectResponse> create(@RequestBody TrackedObjectRequest request) {
            TrackedObject created = service.create(TrackedObjectMapper.toEntity(null, request));
            TrackedObjectResponse response = TrackedObjectMapper.toResponse(created);
            return ResponseEntity
                    .created(URI.create("/api/tracked-objects" + created.getId()))
                    .body(response);
        }

        @PutMapping("/{id}")
                public ResponseEntity<TrackedObjectResponse> update(
                        @PathVariable Long id,
                        @RequestBody TrackedObjectRequest request) {
                return service.update(id, TrackedObjectMapper.toEntity(id, request))
                        .map(TrackedObjectMapper::toResponse)
                        .map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
        }

        @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
      }

    }

