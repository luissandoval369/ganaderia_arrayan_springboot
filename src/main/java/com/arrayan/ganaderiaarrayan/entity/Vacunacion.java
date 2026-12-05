
package com.arrayan.ganaderiaarrayan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "Vacunacion")
public class Vacunacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVacunacion")
    private Integer idVacunacion;

    @NotNull(message = "El ID del animal es obligatorio")
    @Column(name = "idAnimal", nullable = false)
    private Integer idAnimal;

    @NotNull(message = "El ID del veterinario es obligatorio")
    @Column(name = "idVeterinario", nullable = false)
    private Integer idVeterinario;

    @NotBlank(message = "El tipo de vacuna es obligatorio")
    @Size(max = 100)
    @Column(name = "tipoVacuna", nullable = false, length = 100)
    private String tipoVacuna;

    @NotNull(message = "La fecha de vacunación es obligatoria")
    @Column(name = "fechaVacunacion", nullable = false)
    private LocalDate fechaVacunacion;

    @Size(max = 255)
    @Column(name = "observacion", length = 255)
    private String observacion;

    public Vacunacion() {
    }

    public Integer getIdVacunacion() {
        return idVacunacion;
    }

    public void setIdVacunacion(Integer idVacunacion) {
        this.idVacunacion = idVacunacion;
    }

    public Integer getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(Integer idAnimal) {
        this.idAnimal = idAnimal;
    }

    public Integer getIdVeterinario() {
        return idVeterinario;
    }

    public void setIdVeterinario(Integer idVeterinario) {
        this.idVeterinario = idVeterinario;
    }

    public String getTipoVacuna() {
        return tipoVacuna;
    }

    public void setTipoVacuna(String tipoVacuna) {
        this.tipoVacuna = tipoVacuna;
    }

    public LocalDate getFechaVacunacion() {
        return fechaVacunacion;
    }

    public void setFechaVacunacion(LocalDate fechaVacunacion) {
        this.fechaVacunacion = fechaVacunacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
