package io.bootify.safe_ctg.controller;

import io.bootify.safe_ctg.domain.Usuario;
import io.bootify.safe_ctg.repos.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario usuario) {
        Usuario user = usuarioRepository.findByNombre(usuario.getNombre());

        if (user == null) {
            return ResponseEntity.status(404).body("Usuario no encontrado");
        }

        // El campo contrasena se desencripta automáticamente gracias al converter
        // Comparamos el texto plano ingresado con el desencriptado de la BD
        if (!user.getContrasena().equals(usuario.getContrasena())) {
            return ResponseEntity.status(401).body("Contraseña incorrecta");
        }

        // Evitamos devolver la contraseña en la respuesta
        var response = new java.util.HashMap<String, Object>();
        response.put("id", user.getId());
        response.put("nombre", user.getNombre());
        response.put("correo", user.getCorreo());
        response.put("rol", user.getRol());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody Usuario nuevoUsuario) {
        if (usuarioRepository.findByNombre(nuevoUsuario.getNombre()) != null) {
            return ResponseEntity.badRequest().body("Usuario ya existe");
        }

        // El campo contrasena se encripta automáticamente gracias al converter
        usuarioRepository.save(nuevoUsuario);
        return ResponseEntity.ok("Registro exitoso");
    }
}
