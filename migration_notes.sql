-- Script para migrar contraseñas existentes a encriptadas
-- ⚠️ SOLO EJECUTAR UNA VEZ Y HACER BACKUP PRIMERO

-- Este script es informativo. Debido a que Java maneja la encriptación,
-- se recomienda hacer la migración usando un script Java.

-- Opción 1: Limpiar datos de prueba (si es necesario)
-- DELETE FROM usuario WHERE id > 0;

-- Opción 2: Con la nueva aplicación, las contraseñas se encriptarán automáticamente
-- al guardar nuevos usuarios o actualizar contraseñas.

-- Opción 3: Si necesitas actualizar contraseñas existentes sin encriptación,
-- crea un script Java que:
-- 1. Lee todos los usuarios
-- 2. Encripta cada contraseña con EncryptionUtil.encrypt()
-- 3. Guarda el usuario actualizado

-- Ejemplo en Java (ejecutar como un CommandLineRunner o aplicación):
/*
@Component
public class EncryptionMigration implements CommandLineRunner {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Override
    public void run(String... args) throws Exception {
        List<Usuario> usuarios = usuarioRepository.findAll();
        
        for (Usuario usuario : usuarios) {
            String contrasenaPlana = usuario.getContrasena();
            // Si no está encriptada, encriptarla
            if (!contrasenaPlana.contains("=")) { // Encriptadas terminan con '='
                usuario.setContrasena(contrasenaPlana);
                usuarioRepository.save(usuario);
                System.out.println("Contraseña encriptada para: " + usuario.getNombre());
            }
        }
        
        System.out.println("Migración completada");
    }
}
*/
