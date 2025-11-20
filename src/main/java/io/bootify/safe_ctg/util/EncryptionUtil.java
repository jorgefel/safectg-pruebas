package io.bootify.safe_ctg.util;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * Utilidad para encriptar y desencriptar contraseñas usando AES.
 * Permite reversibilidad: encriptar y desencriptar cuando sea necesario.
 */
public class EncryptionUtil {

    // Clave secreta de 256 bits - CAMBIA ESTO A UNA CLAVE SEGURA EN PRODUCCIÓN
    // Se recomienda guardar esta en variables de entorno o archivos de configuración seguros
    private static final String SECRET_KEY = "MySecureKey12345MySecureKey12345";
    private static final String ALGORITHM = "AES";

    /**
     * Encripta una contraseña en texto plano.
     *
     * @param password la contraseña en texto plano
     * @return la contraseña encriptada en Base64
     * @throws Exception si hay error en la encriptación
     */
    public static String encrypt(String password) throws Exception {
        SecretKey key = getSecretKey();
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(password.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    /**
     * Desencripta una contraseña encriptada.
     *
     * @param encryptedPassword la contraseña encriptada en Base64
     * @return la contraseña en texto plano
     * @throws Exception si hay error en la desencriptación
     */
    public static String decrypt(String encryptedPassword) throws Exception {
        SecretKey key = getSecretKey();
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decodedBytes = Base64.getDecoder().decode(encryptedPassword);
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);
        return new String(decryptedBytes);
    }

    /**
     * Obtiene la clave secreta para encriptación/desencriptación.
     *
     * @return la clave secreta
     */
    private static SecretKey getSecretKey() {
        byte[] decodedKey = new byte[32]; // 256 bits
        byte[] secretKeyBytes = SECRET_KEY.getBytes();
        System.arraycopy(secretKeyBytes, 0, decodedKey, 0, Math.min(secretKeyBytes.length, decodedKey.length));
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, ALGORITHM);
    }
}
