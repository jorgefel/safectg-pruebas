package io.bootify.safe_ctg.repos;

import io.bootify.safe_ctg.domain.PersonaAfectada;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PersonaAfectadaRepository extends JpaRepository<PersonaAfectada, Long> {

    PersonaAfectada findFirstByPersonaRegistradasId(Long id);

}
