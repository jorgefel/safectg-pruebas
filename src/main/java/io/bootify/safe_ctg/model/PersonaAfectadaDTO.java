package io.bootify.safe_ctg.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class PersonaAfectadaDTO {

    private Long id;

    @NotNull
    private Integer documento;

    @NotNull
    @Size(max = 125)
    private String nombre;

    @NotNull
    private Integer edad;

    @NotNull
    @Size(max = 50)
    private String genero;

    @NotNull
    @Size(max = 10)
    private String telefono;

    @NotNull
    @Size(max = 150)
    private String direccion;

    @NotNull
    @Size(max = 150)
    private String correo;

    private Long personaRegistradas;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Integer getDocumento() {
        return documento;
    }

    public void setDocumento(final Integer documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(final Integer edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(final String genero) {
        this.genero = genero;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(final String correo) {
        this.correo = correo;
    }

    public Long getPersonaRegistradas() {
        return personaRegistradas;
    }

    public void setPersonaRegistradas(final Long personaRegistradas) {
        this.personaRegistradas = personaRegistradas;
    }

}
