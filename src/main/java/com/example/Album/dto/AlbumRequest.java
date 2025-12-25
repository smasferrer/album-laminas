package com.example.Album.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AlbumRequest {

  @NotBlank(message = "El nombre es obligatorio")
  private String nombre;

  private String descripcion;

  @NotNull(message = "El total de láminas es obligatorio")
  @Min(value = 1, message = "El total de láminas debe ser mayor que cero")
  private Integer totalLaminas;

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public Integer getTotalLaminas() {
    return totalLaminas;
  }

  public void setTotalLaminas(Integer totalLaminas) {
    this.totalLaminas = totalLaminas;
  }
}
