package com.finanzafamiliar.validado.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Entidad Movimiento con reglas de Bean Validation.
 */
@Entity
@Table(name = "movimientos")
public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La descripcion es obligatoria")
    @Size(min = 3, max = 150, message = "La descripcion debe tener entre 3 y 150 caracteres")
    private String descripcion;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "Ingreso|Gasto", message = "El tipo debe ser Ingreso o Gasto")
    private String tipo;

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor a cero")
    private Double monto;

    @NotBlank(message = "El responsable es obligatorio")
    private String responsable;

    public Movimiento() {}

    public Movimiento(String descripcion, String tipo, Double monto, String responsable) {
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.monto = monto;
        this.responsable = responsable;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
}