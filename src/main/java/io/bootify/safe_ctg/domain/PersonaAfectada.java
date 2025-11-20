package io.bootify.safe_ctg.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.HashSet;
import java.util.Set;


@Entity
public class PersonaAfectada {

    @Id
    @Column(nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer documento;

    @Column(nullable = false, length = 125)
    private String nombre;

    @Column(nullable = false)
    private Integer edad;

    @Column(nullable = false, length = 50)
    private String genero;

    @Column(nullable = false, length = 10)
    private String telefono;

    @Column(nullable = false, length = 150)
    private String direccion;

    @Column(nullable = false, length = 150)
    private String correo;

    @OneToMany(mappedBy = "personaAfectadas")
    private Set<IncidenteSeguridad> incidentes = new HashSet<>();

    @OneToMany(mappedBy = "personaAfectada")
    private Set<CasoVulnerabilidad> casos = new HashSet<>();

    @OneToMany(mappedBy = "personaAfectada")
    private Set<SolicitudAsistencia> solicitudes = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "persona_registradas_id")
    private Usuario personaRegistradas;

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

    public Set<IncidenteSeguridad> getIncidentes() {
        return incidentes;
    }

    public void setIncidentes(final Set<IncidenteSeguridad> incidentes) {
        this.incidentes = incidentes;
    }

    public Set<CasoVulnerabilidad> getCasos() {
        return casos;
    }

    public void setCasos(final Set<CasoVulnerabilidad> casos) {
        this.casos = casos;
    }

    public Set<SolicitudAsistencia> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(final Set<SolicitudAsistencia> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public Usuario getPersonaRegistradas() {
        return personaRegistradas;
    }

    public void setPersonaRegistradas(final Usuario personaRegistradas) {
        this.personaRegistradas = personaRegistradas;
    }

}
