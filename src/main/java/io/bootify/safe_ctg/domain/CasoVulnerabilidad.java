package io.bootify.safe_ctg.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class CasoVulnerabilidad {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String tipo;

    @Column(nullable = false)
    private String descipcion;

    @Column(nullable = false, length = 50)
    private String gravedad;

    @Column(nullable = false, length = 50)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "persona_afectada_id")
    private PersonaAfectada personaAfectada;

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

    public PersonaAfectada getPersonaAfectada() {
        return personaAfectada;
    }

    public void setPersonaAfectada(final PersonaAfectada personaAfectada) {
        this.personaAfectada = personaAfectada;
    }

}
