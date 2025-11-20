package io.bootify.safe_ctg.service;

import io.bootify.safe_ctg.domain.IncidenteSeguridad;
import io.bootify.safe_ctg.domain.PersonaAfectada;
import io.bootify.safe_ctg.events.BeforeDeletePersonaAfectada;
import io.bootify.safe_ctg.model.IncidenteSeguridadDTO;
import io.bootify.safe_ctg.repos.IncidenteSeguridadRepository;
import io.bootify.safe_ctg.repos.PersonaAfectadaRepository;
import io.bootify.safe_ctg.util.NotFoundException;
import io.bootify.safe_ctg.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class IncidenteSeguridadService {

    private final IncidenteSeguridadRepository incidenteSeguridadRepository;
    private final PersonaAfectadaRepository personaAfectadaRepository;

    public IncidenteSeguridadService(
            final IncidenteSeguridadRepository incidenteSeguridadRepository,
            final PersonaAfectadaRepository personaAfectadaRepository) {
        this.incidenteSeguridadRepository = incidenteSeguridadRepository;
        this.personaAfectadaRepository = personaAfectadaRepository;
    }

    public List<IncidenteSeguridadDTO> findAll() {
        final List<IncidenteSeguridad> incidenteSeguridads = incidenteSeguridadRepository.findAll(Sort.by("id"));
        return incidenteSeguridads.stream()
                .map(incidenteSeguridad -> mapToDTO(incidenteSeguridad, new IncidenteSeguridadDTO()))
                .toList();
    }

    public IncidenteSeguridadDTO get(final Long id) {
        return incidenteSeguridadRepository.findById(id)
                .map(incidenteSeguridad -> mapToDTO(incidenteSeguridad, new IncidenteSeguridadDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        final IncidenteSeguridad incidenteSeguridad = new IncidenteSeguridad();
        mapToEntity(incidenteSeguridadDTO, incidenteSeguridad);
        return incidenteSeguridadRepository.save(incidenteSeguridad).getId();
    }

    public void update(final Long id, final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        final IncidenteSeguridad incidenteSeguridad = incidenteSeguridadRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(incidenteSeguridadDTO, incidenteSeguridad);
        incidenteSeguridadRepository.save(incidenteSeguridad);
    }

    public void delete(final Long id) {
        final IncidenteSeguridad incidenteSeguridad = incidenteSeguridadRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        incidenteSeguridadRepository.delete(incidenteSeguridad);
    }

    private IncidenteSeguridadDTO mapToDTO(final IncidenteSeguridad incidenteSeguridad,
            final IncidenteSeguridadDTO incidenteSeguridadDTO) {
        incidenteSeguridadDTO.setId(incidenteSeguridad.getId());
        incidenteSeguridadDTO.setTipo(incidenteSeguridad.getTipo());
        incidenteSeguridadDTO.setDescripcion(incidenteSeguridad.getDescripcion());
        incidenteSeguridadDTO.setFecha(incidenteSeguridad.getFecha());
        incidenteSeguridadDTO.setHora(incidenteSeguridad.getHora());
        incidenteSeguridadDTO.setLugar(incidenteSeguridad.getLugar());
        incidenteSeguridadDTO.setPersonaAfectadas(incidenteSeguridad.getPersonaAfectadas() == null ? null : incidenteSeguridad.getPersonaAfectadas().getId());
        return incidenteSeguridadDTO;
    }

    private IncidenteSeguridad mapToEntity(final IncidenteSeguridadDTO incidenteSeguridadDTO,
            final IncidenteSeguridad incidenteSeguridad) {
        incidenteSeguridad.setTipo(incidenteSeguridadDTO.getTipo());
        incidenteSeguridad.setDescripcion(incidenteSeguridadDTO.getDescripcion());
        incidenteSeguridad.setFecha(incidenteSeguridadDTO.getFecha());
        incidenteSeguridad.setHora(incidenteSeguridadDTO.getHora());
        incidenteSeguridad.setLugar(incidenteSeguridadDTO.getLugar());
        final PersonaAfectada personaAfectadas = incidenteSeguridadDTO.getPersonaAfectadas() == null ? null : personaAfectadaRepository.findById(incidenteSeguridadDTO.getPersonaAfectadas())
                .orElseThrow(() -> new NotFoundException("personaAfectadas not found"));
        incidenteSeguridad.setPersonaAfectadas(personaAfectadas);
        return incidenteSeguridad;
    }

    @EventListener(BeforeDeletePersonaAfectada.class)
    public void on(final BeforeDeletePersonaAfectada event) {
        final ReferencedException referencedException = new ReferencedException();
        final IncidenteSeguridad personaAfectadasIncidenteSeguridad = incidenteSeguridadRepository.findFirstByPersonaAfectadasId(event.getId());
        if (personaAfectadasIncidenteSeguridad != null) {
            referencedException.setKey("personaAfectada.incidenteSeguridad.personaAfectadas.referenced");
            referencedException.addParam(personaAfectadasIncidenteSeguridad.getId());
            throw referencedException;
        }
    }

}
