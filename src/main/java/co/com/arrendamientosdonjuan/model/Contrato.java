package co.com.arrendamientosdonjuan.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

/** Información esencial de un contrato de arrendamiento. */
public class Contrato {
    private Long id;
    @NotBlank(message = "El nombre del arrendatario es obligatorio")
    private String arrendatario;
    @NotBlank(message = "La dirección del inmueble es obligatoria")
    private String direccionInmueble;
    @PositiveOrZero(message = "El valor mensual no puede ser negativo")
    private double valorMensual;
    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    public Contrato() {}
    public Contrato(Long id, String arrendatario, String direccionInmueble, double valorMensual, String estado) {
        this.id = id; this.arrendatario = arrendatario; this.direccionInmueble = direccionInmueble;
        this.valorMensual = valorMensual; this.estado = estado;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getArrendatario() { return arrendatario; }
    public void setArrendatario(String arrendatario) { this.arrendatario = arrendatario; }
    public String getDireccionInmueble() { return direccionInmueble; }
    public void setDireccionInmueble(String direccionInmueble) { this.direccionInmueble = direccionInmueble; }
    public double getValorMensual() { return valorMensual; }
    public void setValorMensual(double valorMensual) { this.valorMensual = valorMensual; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
