package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.domain.Usuario;
import io.bootify.safe_ctg.repos.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para recuperación de contraseñas.
 * Permite a los usuarios recuperar su contraseña desencriptándola de la BD.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RecuperacionContraseñaController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Recupera la contraseña del usuario por su email.
     * En producción, deberías enviar esto por email en lugar de devolverlo directamente.
     *
     * @param correo el email del usuario
     * @return la contraseña desencriptada (SOLO para demostraciones)
     */
    @PostMapping("/recuperar-contrasena")
    public ResponseEntity<?> recuperarContrasena(@RequestParam String correo) {
        Usuario user = usuarioRepository.findByCorreo(correo);

        if (user == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }

        // La contraseña se desencripta automáticamente del campo de la BD
        var response = new java.util.HashMap<String, Object>();
        response.put("mensaje", "Contraseña recuperada exitosamente");
        response.put("contrasena", user.getContrasena());
        response.put("nota", "En producción, esta contraseña se enviaría por email en lugar de ser mostrada");

        return ResponseEntity.ok(response);
    }

    /**
     * Cambia la contraseña de un usuario.
     *
     * @param usuarioId el ID del usuario
     * @param nuevaContrasena la nueva contraseña en texto plano
     * @return confirmación del cambio
     */
    @PostMapping("/cambiar-contrasena/{usuarioId}")
    public ResponseEntity<?> cambiarContrasena(
            @PathVariable Long usuarioId,
            @RequestParam String nuevaContrasena) {

        Usuario user = usuarioRepository.findById(usuarioId).orElse(null);

        if (user == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }

        // La nueva contraseña se encripta automáticamente al guardar
        user.setContrasena(nuevaContrasena);
        usuarioRepository.save(user);

        return ResponseEntity.ok("Contraseña cambiada exitosamente");
    }
}
