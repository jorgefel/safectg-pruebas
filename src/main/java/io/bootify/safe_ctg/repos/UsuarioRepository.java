package io.bootify.safe_ctg.repos;

import io.bootify.safe_ctg.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByNombre(String nombre);
    Usuario findByCorreo(String correo);
}
