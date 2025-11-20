package io.bootify.safe_ctg.rest;

import io.bootify.safe_ctg.model.SolicitudAsistenciaDTO;
import io.bootify.safe_ctg.service.SolicitudAsistenciaService;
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
@RequestMapping(value = "/api/solicitudAsistencias", produces = MediaType.APPLICATION_JSON_VALUE)
public class SolicitudAsistenciaResource {

    private final SolicitudAsistenciaService solicitudAsistenciaService;

    public SolicitudAsistenciaResource(
            final SolicitudAsistenciaService solicitudAsistenciaService) {
        this.solicitudAsistenciaService = solicitudAsistenciaService;
    }

    @GetMapping
    public ResponseEntity<List<SolicitudAsistenciaDTO>> getAllSolicitudAsistencias() {
        return ResponseEntity.ok(solicitudAsistenciaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudAsistenciaDTO> getSolicitudAsistencia(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(solicitudAsistenciaService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createSolicitudAsistencia(
            @RequestBody @Valid final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        final Long createdId = solicitudAsistenciaService.create(solicitudAsistenciaDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updateSolicitudAsistencia(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        solicitudAsistenciaService.update(id, solicitudAsistenciaDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolicitudAsistencia(
            @PathVariable(name = "id") final Long id) {
        solicitudAsistenciaService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
