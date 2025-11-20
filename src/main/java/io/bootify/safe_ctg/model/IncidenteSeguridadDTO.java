package io.bootify.safe_ctg.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public class IncidenteSeguridadDTO {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String tipo;

    @NotNull
    @Size(max = 255)
    private String descripcion;

    @NotNull
    private LocalDate fecha;

    @NotNull
    @Size(max = 125)
    private String hora;

    @NotNull
    @Size(max = 150)
    private String lugar;

    private Long personaAfectadas;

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

    public String getHora() {
        return hora;
    }

    public void setHora(final String hora) {
        this.hora = hora;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(final String lugar) {
        this.lugar = lugar;
    }

    public Long getPersonaAfectadas() {
        return personaAfectadas;
    }

    public void setPersonaAfectadas(final Long personaAfectadas) {
        this.personaAfectadas = personaAfectadas;
    }

}
