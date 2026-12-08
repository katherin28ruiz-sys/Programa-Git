package co.com.arrendamientosdonjuan.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

/** Representa un inmueble disponible para arrendamiento. */
public class Inmueble {
    private Long id;
    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;
    @NotBlank(message = "El tipo de inmueble es obligatorio")
    private String tipo;
    @PositiveOrZero(message = "El canon no puede ser negativo")
    private double canonMensual;
    private boolean disponible;

    public Inmueble() {}

    public Inmueble(Long id, String direccion, String tipo, double canonMensual, boolean disponible) {
        this.id = id;
        this.direccion = direccion;
        this.tipo = tipo;
        this.canonMensual = canonMensual;
        this.disponible = disponible;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getCanonMensual() { return canonMensual; }
    public void setCanonMensual(double canonMensual) { this.canonMensual = canonMensual; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
