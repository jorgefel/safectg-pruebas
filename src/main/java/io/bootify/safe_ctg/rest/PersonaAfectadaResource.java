package io.bootify.safe_ctg.rest;

import io.bootify.safe_ctg.model.PersonaAfectadaDTO;
import io.bootify.safe_ctg.service.PersonaAfectadaService;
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
@RequestMapping(value = "/api/personaAfectadas", produces = MediaType.APPLICATION_JSON_VALUE)
public class PersonaAfectadaResource {

    private final PersonaAfectadaService personaAfectadaService;

    public PersonaAfectadaResource(final PersonaAfectadaService personaAfectadaService) {
        this.personaAfectadaService = personaAfectadaService;
    }

    @GetMapping
    public ResponseEntity<List<PersonaAfectadaDTO>> getAllPersonaAfectadas() {
        return ResponseEntity.ok(personaAfectadaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonaAfectadaDTO> getPersonaAfectada(
            @PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(personaAfectadaService.get(id));
    }

    @PostMapping
    public ResponseEntity<Long> createPersonaAfectada(
            @RequestBody @Valid final PersonaAfectadaDTO personaAfectadaDTO) {
        final Long createdId = personaAfectadaService.create(personaAfectadaDTO);
        return new ResponseEntity<>(createdId, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> updatePersonaAfectada(@PathVariable(name = "id") final Long id,
            @RequestBody @Valid final PersonaAfectadaDTO personaAfectadaDTO) {
        personaAfectadaService.update(id, personaAfectadaDTO);
        return ResponseEntity.ok(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePersonaAfectada(@PathVariable(name = "id") final Long id) {
        personaAfectadaService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
