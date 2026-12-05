
package com.arrayan.ganaderiaarrayan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Ganado")
public class Ganado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAnimal")
    private Integer idAnimal;

    @NotBlank(message = "El nombre del animal es obligatorio")
    @Size(max = 50)
    @Column(name = "nombreAnimal", nullable = false, length = 50)
    private String nombreAnimal;

    @NotBlank(message = "La raza es obligatoria")
    @Size(max = 50)
    @Column(name = "razaAnimal", nullable = false, length = 50)
    private String razaAnimal;

    @NotBlank(message = "El sexo es obligatorio")
    @Size(max = 10)
    @Column(name = "sexoAnimal", nullable = false, length = 10)
    private String sexoAnimal;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Column(name = "fechaNacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "0.01", message = "El peso debe ser mayor que cero")
    @Digits(integer = 4, fraction = 2)
    @Column(name = "pesoAnimal", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoAnimal;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 30)
    @Column(name = "estadoAnimal", nullable = false, length = 30)
    private String estadoAnimal;

    public Ganado() {
    }

    public Integer getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(Integer idAnimal) {
        this.idAnimal = idAnimal;
    }

    public String getNombreAnimal() {
        return nombreAnimal;
    }

    public void setNombreAnimal(String nombreAnimal) {
        this.nombreAnimal = nombreAnimal;
    }

    public String getRazaAnimal() {
        return razaAnimal;
    }

    public void setRazaAnimal(String razaAnimal) {
        this.razaAnimal = razaAnimal;
    }

    public String getSexoAnimal() {
        return sexoAnimal;
    }

    public void setSexoAnimal(String sexoAnimal) {
        this.sexoAnimal = sexoAnimal;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public BigDecimal getPesoAnimal() {
        return pesoAnimal;
    }

    public void setPesoAnimal(BigDecimal pesoAnimal) {
        this.pesoAnimal = pesoAnimal;
    }

    public String getEstadoAnimal() {
        return estadoAnimal;
    }

    public void setEstadoAnimal(String estadoAnimal) {
        this.estadoAnimal = estadoAnimal;
    }
}
