package com.example.Album.dto;

import com.example.Album.entity.EstadoLamina;

public class LaminaResponse {
  private Long id;
  private Long albumId;
  private Integer numero;
  private String nombre;
  private EstadoLamina estado;
  private Integer cantidadRepetidas;
  private String fotoUrl;

  public LaminaResponse() {}

  public LaminaResponse(
      Long id,
      Long albumId,
      Integer numero,
      String nombre,
      EstadoLamina estado,
      Integer cantidadRepetidas,
      String fotoUrl) {
    this.id = id;
    this.albumId = albumId;
    this.numero = numero;
    this.nombre = nombre;
    this.estado = estado;
    this.cantidadRepetidas = cantidadRepetidas;
    this.fotoUrl = fotoUrl;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getAlbumId() {
    return albumId;
  }

  public void setAlbumId(Long albumId) {
    this.albumId = albumId;
  }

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
