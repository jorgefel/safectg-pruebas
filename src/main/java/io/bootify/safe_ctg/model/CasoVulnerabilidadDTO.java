package io.bootify.safe_ctg.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class CasoVulnerabilidadDTO {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String tipo;

    @NotNull
    @Size(max = 255)
    private String descipcion;

    @NotNull
    @Size(max = 50)
    private String gravedad;

    @NotNull
    @Size(max = 50)
    private String estado;

    private Long personaAfectada;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(final String tipo) {
        this.tipo = tipo;
    }

    public String getDescipcion() {
        return descipcion;
    }

    public void setDescipcion(final String descipcion) {
        this.descipcion = descipcion;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(final String gravedad) {
        this.gravedad = gravedad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
    }

    public Long getPersonaAfectada() {
        return personaAfectada;
    }

    public void setPersonaAfectada(final Long personaAfectada) {
        this.personaAfectada = personaAfectada;
    }

}
