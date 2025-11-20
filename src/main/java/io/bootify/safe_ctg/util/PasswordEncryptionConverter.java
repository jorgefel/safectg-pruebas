package io.bootify.safe_ctg.util;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Conversor de JPA que automáticamente encripta y desencripta contraseñas.
 * Se aplica automáticamente al campo de contraseña en la entidad Usuario.
 */
@Converter(autoApply = false)
public class PasswordEncryptionConverter implements AttributeConverter<String, String> {

    /**
     * Convierte la contraseña de texto plano a encriptada antes de guardar en BD.
     *
     * @param attribute la contraseña en texto plano
     * @return la contraseña encriptada
     */
    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return attribute;
        }
        try {
            return EncryptionUtil.encrypt(attribute);
        } catch (Exception e) {
            throw new RuntimeException("Error encriptando contraseña: " + e.getMessage(), e);
        }
    }

    /**
     * Convierte la contraseña de encriptada a texto plano al cargar de BD.
     *
     * @param dbData la contraseña encriptada
     * @return la contraseña en texto plano
     */
    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return dbData;
        }
        try {
            return EncryptionUtil.decrypt(dbData);
        } catch (Exception e) {
            throw new RuntimeException("Error desencriptando contraseña: " + e.getMessage(), e);
        }
    }
}
