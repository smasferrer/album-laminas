package com.example.Album.dto;

public class FaltanteResponse {
  private Integer numero;
  private String estado;

  public FaltanteResponse() {}

  public FaltanteResponse(Integer numero, String estado) {
    this.numero = numero;
    this.estado = estado;
  }

  public Integer getNumero() {
    return numero;
  }

  public void setNumero(Integer numero) {
    this.numero = numero;
  }

  public String getEstado() {
    return estado;
  }

  public void setEstado(String estado) {
    this.estado = estado;
  }
}
