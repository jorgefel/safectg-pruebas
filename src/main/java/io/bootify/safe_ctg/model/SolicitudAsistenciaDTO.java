package io.bootify.safe_ctg.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public class SolicitudAsistenciaDTO {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String tipoAsistencia;

    @NotNull
    @Size(max = 255)
    private String descripcion;

    @NotNull
    private LocalDate fecha;

    private Long personaAfectada;

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getTipoAsistencia() {
        return tipoAsistencia;
    }

    public void setTipoAsistencia(final String tipoAsistencia) {
        this.tipoAsistencia = tipoAsistencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(final LocalDate fecha) {
        this.fecha = fecha;
    }

    public Long getPersonaAfectada() {
        return personaAfectada;
    }

    public void setPersonaAfectada(final Long personaAfectada) {
        this.personaAfectada = personaAfectada;
    }

}
