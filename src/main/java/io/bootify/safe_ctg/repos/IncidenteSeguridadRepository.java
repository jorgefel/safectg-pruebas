package io.bootify.safe_ctg.repos;

import io.bootify.safe_ctg.domain.IncidenteSeguridad;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IncidenteSeguridadRepository extends JpaRepository<IncidenteSeguridad, Long> {

    IncidenteSeguridad findFirstByPersonaAfectadasId(Long id);

}
