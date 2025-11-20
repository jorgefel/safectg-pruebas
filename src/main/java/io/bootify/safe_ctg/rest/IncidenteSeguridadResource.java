package io.bootify.safe_ctg.rest;

import io.bootify.safe_ctg.model.IncidenteSeguridadDTO;
import io.bootify.safe_ctg.service.IncidenteSeguridadService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/incidenteSeguridads", produces = MediaType.APPLICATION_JSON_VALUE)
public class IncidenteSeguridadResource {

    private final IncidenteSeguridadService incidenteSeguridadService;

    public IncidenteSeguridadResource(final IncidenteSeguridadService incidenteSeguridadService) {
        this.incidenteSeguridadService = incidenteSeguridadService;
    }

    @GetMapping
    public ResponseEntity<List<IncidenteSeguridadDTO>> getAllIncidenteSeguridads() {
        return ResponseEntity.ok(incidenteSeguridadService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidenteSeguridadDTO> getIncidenteSeguridad(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(incidenteSeguridadService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createIncidenteSeguridad(
            @RequestBody @Valid final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        final Long createdId = incidenteSeguridadService.create(incidenteSeguridadDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateIncidenteSeguridad(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        incidenteSeguridadService.update(id, incidenteSeguridadDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncidenteSeguridad(@PathVariable(name = "id") final Long id) {
        incidenteSeguridadService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
