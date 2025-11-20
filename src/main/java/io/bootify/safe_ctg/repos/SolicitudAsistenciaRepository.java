package io.bootify.safe_ctg.repos;

import io.bootify.safe_ctg.domain.SolicitudAsistencia;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SolicitudAsistenciaRepository extends JpaRepository<SolicitudAsistencia, Long> {

    SolicitudAsistencia findFirstByPersonaAfectadaId(Long id);

}
