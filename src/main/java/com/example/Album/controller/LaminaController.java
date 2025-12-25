package com.example.Album.controller;

import com.example.Album.dto.FaltanteResponse;
import com.example.Album.dto.FileUploadResponse;
import com.example.Album.dto.LaminaRequest;
import com.example.Album.dto.LaminaResponse;
import com.example.Album.service.LaminaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/albums")
public class LaminaController {

  private final LaminaService laminaService;

  public LaminaController(LaminaService laminaService) {
    this.laminaService = laminaService;
  }

  @PostMapping("/{albumId}/laminas")
  public ResponseEntity<LaminaResponse> createLamina(
      @PathVariable Long albumId, @Valid @RequestBody LaminaRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(laminaService.createLamina(albumId, request));
  }

  @GetMapping("/{albumId}/laminas")
  public List<LaminaResponse> listLaminas(@PathVariable Long albumId) {
    return laminaService.getLaminas(albumId);
  }

  @PutMapping("/{albumId}/laminas/{laminaId}")
  public LaminaResponse updateLamina(
      @PathVariable Long albumId,
      @PathVariable Long laminaId,
      @Valid @RequestBody LaminaRequest request) {
    return laminaService.updateLamina(albumId, laminaId, request);
  }

  @DeleteMapping("/{albumId}/laminas/{laminaId}")
  public ResponseEntity<Void> deleteLamina(
      @PathVariable Long albumId, @PathVariable Long laminaId) {
    laminaService.deleteLamina(albumId, laminaId);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{albumId}/laminas/bulk")
  public List<LaminaResponse> bulkUpsert(
      @PathVariable Long albumId, @Valid @RequestBody List<@Valid LaminaRequest> requests) {
    return laminaService.bulkUpsert(albumId, requests);
  }

  @GetMapping("/{albumId}/faltantes")
  public List<FaltanteResponse> faltantes(@PathVariable Long albumId) {
    return laminaService.getFaltantes(albumId);
  }

  @GetMapping("/{albumId}/repetidas")
  public List<LaminaResponse> repetidas(@PathVariable Long albumId) {
    return laminaService.getRepetidas(albumId);
  }

  @PostMapping("/{albumId}/laminas/{laminaId}/foto")
  public FileUploadResponse uploadFoto(
      @PathVariable Long albumId,
      @PathVariable Long laminaId,
      @RequestParam("file") MultipartFile file) {
    return laminaService.uploadFoto(albumId, laminaId, file);
  }
}
