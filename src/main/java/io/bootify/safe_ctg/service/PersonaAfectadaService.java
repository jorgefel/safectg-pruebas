package io.bootify.safe_ctg.service;

import io.bootify.safe_ctg.domain.PersonaAfectada;
import io.bootify.safe_ctg.domain.Usuario;
import io.bootify.safe_ctg.events.BeforeDeletePersonaAfectada;
import io.bootify.safe_ctg.events.BeforeDeleteUsuario;
import io.bootify.safe_ctg.model.PersonaAfectadaDTO;
import io.bootify.safe_ctg.repos.PersonaAfectadaRepository;
import io.bootify.safe_ctg.repos.UsuarioRepository;
import io.bootify.safe_ctg.util.CustomCollectors;
import io.bootify.safe_ctg.util.NotFoundException;
import io.bootify.safe_ctg.util.ReferencedException;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class PersonaAfectadaService {

    private final PersonaAfectadaRepository personaAfectadaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ApplicationEventPublisher publisher;

    public PersonaAfectadaService(final PersonaAfectadaRepository personaAfectadaRepository,
            final UsuarioRepository usuarioRepository, final ApplicationEventPublisher publisher) {
        this.personaAfectadaRepository = personaAfectadaRepository;
        this.usuarioRepository = usuarioRepository;
        this.publisher = publisher;
    }

    public List<PersonaAfectadaDTO> findAll() {
        final List<PersonaAfectada> personaAfectadas = personaAfectadaRepository.findAll(Sort.by("id"));
        return personaAfectadas.stream()
                .map(personaAfectada -> mapToDTO(personaAfectada, new PersonaAfectadaDTO()))
                .toList();
    }

    public PersonaAfectadaDTO get(final Long id) {
        return personaAfectadaRepository.findById(id)
                .map(personaAfectada -> mapToDTO(personaAfectada, new PersonaAfectadaDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public Long create(final PersonaAfectadaDTO personaAfectadaDTO) {
        final PersonaAfectada personaAfectada = new PersonaAfectada();
        mapToEntity(personaAfectadaDTO, personaAfectada);
        return personaAfectadaRepository.save(personaAfectada).getId();
    }

    public void update(final Long id, final PersonaAfectadaDTO personaAfectadaDTO) {
        final PersonaAfectada personaAfectada = personaAfectadaRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        mapToEntity(personaAfectadaDTO, personaAfectada);
        personaAfectadaRepository.save(personaAfectada);
    }

    public void delete(final Long id) {
        final PersonaAfectada personaAfectada = personaAfectadaRepository.findById(id)
                .orElseThrow(NotFoundException::new);
        publisher.publishEvent(new BeforeDeletePersonaAfectada(id));
        personaAfectadaRepository.delete(personaAfectada);
    }

    private PersonaAfectadaDTO mapToDTO(final PersonaAfectada personaAfectada,
            final PersonaAfectadaDTO personaAfectadaDTO) {
        personaAfectadaDTO.setId(personaAfectada.getId());
        personaAfectadaDTO.setDocumento(personaAfectada.getDocumento());
        personaAfectadaDTO.setNombre(personaAfectada.getNombre());
        personaAfectadaDTO.setEdad(personaAfectada.getEdad());
        personaAfectadaDTO.setGenero(personaAfectada.getGenero());
        personaAfectadaDTO.setTelefono(personaAfectada.getTelefono());
        personaAfectadaDTO.setDireccion(personaAfectada.getDireccion());
        personaAfectadaDTO.setCorreo(personaAfectada.getCorreo());
        personaAfectadaDTO.setPersonaRegistradas(personaAfectada.getPersonaRegistradas() == null ? null : personaAfectada.getPersonaRegistradas().getId());
        return personaAfectadaDTO;
    }

    private PersonaAfectada mapToEntity(final PersonaAfectadaDTO personaAfectadaDTO,
            final PersonaAfectada personaAfectada) {
        personaAfectada.setDocumento(personaAfectadaDTO.getDocumento());
        personaAfectada.setNombre(personaAfectadaDTO.getNombre());
        personaAfectada.setEdad(personaAfectadaDTO.getEdad());
        personaAfectada.setGenero(personaAfectadaDTO.getGenero());
        personaAfectada.setTelefono(personaAfectadaDTO.getTelefono());
        personaAfectada.setDireccion(personaAfectadaDTO.getDireccion());
        personaAfectada.setCorreo(personaAfectadaDTO.getCorreo());
        final Usuario personaRegistradas = personaAfectadaDTO.getPersonaRegistradas() == null ? null : usuarioRepository.findById(personaAfectadaDTO.getPersonaRegistradas())
                .orElseThrow(() -> new NotFoundException("personaRegistradas not found"));
        personaAfectada.setPersonaRegistradas(personaRegistradas);
        return personaAfectada;
    }

    public Map<Long, String> getPersonaAfectadaValues() {
        return personaAfectadaRepository.findAll(Sort.by("id"))
                .stream()
                .collect(CustomCollectors.toSortedMap(PersonaAfectada::getId, PersonaAfectada::getNombre));
    }

    @EventListener(BeforeDeleteUsuario.class)
    public void on(final BeforeDeleteUsuario event) {
        final ReferencedException referencedException = new ReferencedException();
        final PersonaAfectada personaRegistradasPersonaAfectada = personaAfectadaRepository.findFirstByPersonaRegistradasId(event.getId());
        if (personaRegistradasPersonaAfectada != null) {
            referencedException.setKey("usuario.personaAfectada.personaRegistradas.referenced");
            referencedException.addParam(personaRegistradasPersonaAfectada.getId());
            throw referencedException;
        }
    }

}
