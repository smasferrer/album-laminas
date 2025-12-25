package com.example.Album.dto;

import com.example.Album.entity.EstadoLamina;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LaminaRequest {

  @NotNull(message = "El número es obligatorio")
  @Min(value = 1, message = "El número debe ser mayor que cero")
  private Integer numero;

  @NotBlank(message = "El nombre es obligatorio")
  private String nombre;

  @NotNull(message = "El estado es obligatorio")
  private EstadoLamina estado;

  @NotNull(message = "La cantidad de repetidas es obligatoria")
  @Min(value = 0, message = "La cantidad de repetidas no puede ser negativa")
  private Integer cantidadRepetidas;

  private String fotoUrl;

  public Integer getNumero() {
    return numero;
  }

  public void setNumero(Integer numero) {
    this.numero = numero;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public EstadoLamina getEstado() {
    return estado;
  }

  public void setEstado(EstadoLamina estado) {
    this.estado = estado;
  }

  public Integer getCantidadRepetidas() {
    return cantidadRepetidas;
  }

  public void setCantidadRepetidas(Integer cantidadRepetidas) {
    this.cantidadRepetidas = cantidadRepetidas;
  }

  public String getFotoUrl() {
    return fotoUrl;
  }

  public void setFotoUrl(String fotoUrl) {
    this.fotoUrl = fotoUrl;
  }
}
