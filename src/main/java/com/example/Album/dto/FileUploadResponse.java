package com.example.Album.dto;

public class FileUploadResponse {
  private Long laminaId;
  private String fotoUrl;

  public FileUploadResponse() {}

  public FileUploadResponse(Long laminaId, String fotoUrl) {
    this.laminaId = laminaId;
    this.fotoUrl = fotoUrl;
  }

  public Long getLaminaId() {
    return laminaId;
  }

  public void setLaminaId(Long laminaId) {
    this.laminaId = laminaId;
  }

  public String getFotoUrl() {
    return fotoUrl;
  }

  public void setFotoUrl(String fotoUrl) {
    this.fotoUrl = fotoUrl;
  }
}
