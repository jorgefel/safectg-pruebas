package io.bootify.safe_ctg.repos;

import io.bootify.safe_ctg.domain.CasoVulnerabilidad;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CasoVulnerabilidadRepository extends JpaRepository<CasoVulnerabilidad, Long> {

    CasoVulnerabilidad findFirstByPersonaAfectadaId(Long id);

}
