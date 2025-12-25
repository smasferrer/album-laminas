package com.example.Album.dto;

public class AlbumResponse {
  private Long id;
  private String nombre;
  private String descripcion;
  private Integer totalLaminas;

  public AlbumResponse() {}

  public AlbumResponse(Long id, String nombre, String descripcion, Integer totalLaminas) {
    this.id = id;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.totalLaminas = totalLaminas;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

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
