package io.bootify.safe_ctg.service;

import io.bootify.safe_ctg.domain.CasoVulnerabilidad;
import io.bootify.safe_ctg.domain.PersonaAfectada;
import io.bootify.safe_ctg.events.BeforeDeletePersonaAfectada;
import io.bootify.safe_ctg.model.CasoVulnerabilidadDTO;
import io.bootify.safe_ctg.repos.CasoVulnerabilidadRepository;
import io.bootify.safe_ctg.repos.PersonaAfectadaRepository;
import io.bootify.safe_ctg.util.NotFoundException;
import io.bootify.safe_ctg.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class CasoVulnerabilidadService {

    private final CasoVulnerabilidadRepository casoVulnerabilidadRepository;
    private final PersonaAfectadaRepository personaAfectadaRepository;

    public CasoVulnerabilidadService(
            final CasoVulnerabilidadRepository casoVulnerabilidadRepository,
            final PersonaAfectadaRepository personaAfectadaRepository) {
        this.casoVulnerabilidadRepository = casoVulnerabilidadRepository;
        this.personaAfectadaRepository = personaAfectadaRepository;
    }

    public List<CasoVulnerabilidadDTO> findAll() {
        final List<CasoVulnerabilidad> casoVulnerabilidads = casoVulnerabilidadRepository.findAll(Sort.by("id"));
        return casoVulnerabilidads.stream()
                .map(casoVulnerabilidad -> mapToDTO(casoVulnerabilidad, new CasoVulnerabilidadDTO()))
                .toList();
    }

    public CasoVulnerabilidadDTO get(final Long id) {
        return casoVulnerabilidadRepository.findById(id)
                .map(casoVulnerabilidad -> mapToDTO(casoVulnerabilidad, new CasoVulnerabilidadDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final CasoVulnerabilidadDTO casoVulnerabilidadDTO) {
        final CasoVulnerabilidad casoVulnerabilidad = new CasoVulnerabilidad();
        mapToEntity(casoVulnerabilidadDTO, casoVulnerabilidad);
        return casoVulnerabilidadRepository.save(casoVulnerabilidad).getId();
    }

    public void update(final Long id, final CasoVulnerabilidadDTO casoVulnerabilidadDTO) {
        final CasoVulnerabilidad casoVulnerabilidad = casoVulnerabilidadRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(casoVulnerabilidadDTO, casoVulnerabilidad);
        casoVulnerabilidadRepository.save(casoVulnerabilidad);
    }

    public void delete(final Long id) {
        final CasoVulnerabilidad casoVulnerabilidad = casoVulnerabilidadRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        casoVulnerabilidadRepository.delete(casoVulnerabilidad);
    }

    private CasoVulnerabilidadDTO mapToDTO(final CasoVulnerabilidad casoVulnerabilidad,
            final CasoVulnerabilidadDTO casoVulnerabilidadDTO) {
        casoVulnerabilidadDTO.setId(casoVulnerabilidad.getId());
        casoVulnerabilidadDTO.setTipo(casoVulnerabilidad.getTipo());
        casoVulnerabilidadDTO.setDescipcion(casoVulnerabilidad.getDescipcion());
        casoVulnerabilidadDTO.setGravedad(casoVulnerabilidad.getGravedad());
        casoVulnerabilidadDTO.setEstado(casoVulnerabilidad.getEstado());
        casoVulnerabilidadDTO.setPersonaAfectada(casoVulnerabilidad.getPersonaAfectada() == null ? null : casoVulnerabilidad.getPersonaAfectada().getId());
        return casoVulnerabilidadDTO;
    }

    private CasoVulnerabilidad mapToEntity(final CasoVulnerabilidadDTO casoVulnerabilidadDTO,
            final CasoVulnerabilidad casoVulnerabilidad) {
        casoVulnerabilidad.setTipo(casoVulnerabilidadDTO.getTipo());
        casoVulnerabilidad.setDescipcion(casoVulnerabilidadDTO.getDescipcion());
        casoVulnerabilidad.setGravedad(casoVulnerabilidadDTO.getGravedad());
        casoVulnerabilidad.setEstado(casoVulnerabilidadDTO.getEstado());
        final PersonaAfectada personaAfectada = casoVulnerabilidadDTO.getPersonaAfectada() == null ? null : personaAfectadaRepository.findById(casoVulnerabilidadDTO.getPersonaAfectada())
                .orElseThrow(() -> new NotFoundException("personaAfectada not found"));
        casoVulnerabilidad.setPersonaAfectada(personaAfectada);
        return casoVulnerabilidad;
    }

    @EventListener(BeforeDeletePersonaAfectada.class)
    public void on(final BeforeDeletePersonaAfectada event) {
        final ReferencedException referencedException = new ReferencedException();
        final CasoVulnerabilidad personaAfectadaCasoVulnerabilidad = casoVulnerabilidadRepository.findFirstByPersonaAfectadaId(event.getId());
        if (personaAfectadaCasoVulnerabilidad != null) {
            referencedException.setKey("personaAfectada.casoVulnerabilidad.personaAfectada.referenced");
            referencedException.addParam(personaAfectadaCasoVulnerabilidad.getId());
            throw referencedException;
        }
    }

}
