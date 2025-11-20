package io.bootify.safe_ctg.service;

import io.bootify.safe_ctg.domain.PersonaAfectada;
import io.bootify.safe_ctg.domain.SolicitudAsistencia;
import io.bootify.safe_ctg.events.BeforeDeletePersonaAfectada;
import io.bootify.safe_ctg.model.SolicitudAsistenciaDTO;
import io.bootify.safe_ctg.repos.PersonaAfectadaRepository;
import io.bootify.safe_ctg.repos.SolicitudAsistenciaRepository;
import io.bootify.safe_ctg.util.NotFoundException;
import io.bootify.safe_ctg.util.ReferencedException;
import java.util.List;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class SolicitudAsistenciaService {

    private final SolicitudAsistenciaRepository solicitudAsistenciaRepository;
    private final PersonaAfectadaRepository personaAfectadaRepository;

    public SolicitudAsistenciaService(
            final SolicitudAsistenciaRepository solicitudAsistenciaRepository,
            final PersonaAfectadaRepository personaAfectadaRepository) {
        this.solicitudAsistenciaRepository = solicitudAsistenciaRepository;
        this.personaAfectadaRepository = personaAfectadaRepository;
    }

    public List<SolicitudAsistenciaDTO> findAll() {
        final List<SolicitudAsistencia> solicitudAsistencias = solicitudAsistenciaRepository.findAll(Sort.by("id"));
        return solicitudAsistencias.stream()
                .map(solicitudAsistencia -> mapToDTO(solicitudAsistencia, new SolicitudAsistenciaDTO()))
                .toList();
    }

    public SolicitudAsistenciaDTO get(final Long id) {
        return solicitudAsistenciaRepository.findById(id)
                .map(solicitudAsistencia -> mapToDTO(solicitudAsistencia, new SolicitudAsistenciaDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        final SolicitudAsistencia solicitudAsistencia = new SolicitudAsistencia();
        mapToEntity(solicitudAsistenciaDTO, solicitudAsistencia);
        return solicitudAsistenciaRepository.save(solicitudAsistencia).getId();
    }

    public void update(final Long id, final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        final SolicitudAsistencia solicitudAsistencia = solicitudAsistenciaRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(solicitudAsistenciaDTO, solicitudAsistencia);
        solicitudAsistenciaRepository.save(solicitudAsistencia);
    }

    public void delete(final Long id) {
        final SolicitudAsistencia solicitudAsistencia = solicitudAsistenciaRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        solicitudAsistenciaRepository.delete(solicitudAsistencia);
    }

    private SolicitudAsistenciaDTO mapToDTO(final SolicitudAsistencia solicitudAsistencia,
            final SolicitudAsistenciaDTO solicitudAsistenciaDTO) {
        solicitudAsistenciaDTO.setId(solicitudAsistencia.getId());
        solicitudAsistenciaDTO.setTipoAsistencia(solicitudAsistencia.getTipoAsistencia());
        solicitudAsistenciaDTO.setDescripcion(solicitudAsistencia.getDescripcion());
        solicitudAsistenciaDTO.setFecha(solicitudAsistencia.getFecha());
        solicitudAsistenciaDTO.setPersonaAfectada(solicitudAsistencia.getPersonaAfectada() == null ? null : solicitudAsistencia.getPersonaAfectada().getId());
        return solicitudAsistenciaDTO;
    }

    private SolicitudAsistencia mapToEntity(final SolicitudAsistenciaDTO solicitudAsistenciaDTO,
            final SolicitudAsistencia solicitudAsistencia) {
        solicitudAsistencia.setTipoAsistencia(solicitudAsistenciaDTO.getTipoAsistencia());
        solicitudAsistencia.setDescripcion(solicitudAsistenciaDTO.getDescripcion());
        solicitudAsistencia.setFecha(solicitudAsistenciaDTO.getFecha());
        final PersonaAfectada personaAfectada = solicitudAsistenciaDTO.getPersonaAfectada() == null ? null : personaAfectadaRepository.findById(solicitudAsistenciaDTO.getPersonaAfectada())
                .orElseThrow(() -> new NotFoundException("personaAfectada not found"));
        solicitudAsistencia.setPersonaAfectada(personaAfectada);
        return solicitudAsistencia;
    }

    @EventListener(BeforeDeletePersonaAfectada.class)
    public void on(final BeforeDeletePersonaAfectada event) {
        final ReferencedException referencedException = new ReferencedException();
        final SolicitudAsistencia personaAfectadaSolicitudAsistencia = solicitudAsistenciaRepository.findFirstByPersonaAfectadaId(event.getId());
        if (personaAfectadaSolicitudAsistencia != null) {
            referencedException.setKey("personaAfectada.solicitudAsistencia.personaAfectada.referenced");
            referencedException.addParam(personaAfectadaSolicitudAsistencia.getId());
            throw referencedException;
        }
    }

}
