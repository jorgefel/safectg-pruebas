package io.bootify.safe_ctg.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la encriptación de contraseñas.
 */
public class EncryptionUtilTest {

    @Test
    public void testEncryptionAndDecryption() throws Exception {
        String originalPassword = "MiContraseña123!";
        
        // Encriptar
        String encryptedPassword = EncryptionUtil.encrypt(originalPassword);
        
        // Verificar que está encriptada (no debería ser igual)
        assertNotEquals(originalPassword, encryptedPassword);
        
        // Desencriptar
        String decryptedPassword = EncryptionUtil.decrypt(encryptedPassword);
        
        // Verificar que vuelve a ser igual
        assertEquals(originalPassword, decryptedPassword);
    }

    @Test
    public void testMultipleEncryptions() throws Exception {
        String password = "TestPassword";
        
        // Encriptar dos veces
        String encrypted1 = EncryptionUtil.encrypt(password);
        String encrypted2 = EncryptionUtil.encrypt(password);
        
        // Los textos encriptados pueden ser diferentes (depende del IV)
        // Pero ambos deben desencriptarse al mismo valor original
        assertEquals(EncryptionUtil.decrypt(encrypted1), password);
        assertEquals(EncryptionUtil.decrypt(encrypted2), password);
    }

    @Test
    public void testDecryptionWithWrongKey() throws Exception {
        String password = "TestPassword";
        String encryptedPassword = EncryptionUtil.encrypt(password);
        
        // Cambiar el texto encriptado debería causar error
        assertThrows(Exception.class, () -> {
            EncryptionUtil.decrypt(encryptedPassword + "TAMPERED");
        });
    }

    @Test
    public void testEmptyPassword() throws Exception {
        // Las contraseñas vacías pueden ser problemáticas
        String result = EncryptionUtil.encrypt("");
        assertEquals("", EncryptionUtil.decrypt(result));
    }

    @Test
    public void testSpecialCharacters() throws Exception {
        String password = "P@ssw0rd!#$%&*()[]{}";
        String encryptedPassword = EncryptionUtil.encrypt(password);
        String decryptedPassword = EncryptionUtil.decrypt(encryptedPassword);
        
        assertEquals(password, decryptedPassword);
    }

    @Test
    public void testLongPassword() throws Exception {
        String password = "a".repeat(1000); // Contraseña muy larga
        String encryptedPassword = EncryptionUtil.encrypt(password);
        String decryptedPassword = EncryptionUtil.decrypt(encryptedPassword);
        
        assertEquals(password, decryptedPassword);
    }
}
