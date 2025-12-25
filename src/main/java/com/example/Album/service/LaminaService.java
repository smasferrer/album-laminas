package com.example.Album.service;

import com.example.Album.dto.FaltanteResponse;
import com.example.Album.dto.FileUploadResponse;
import com.example.Album.dto.LaminaRequest;
import com.example.Album.dto.LaminaResponse;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface LaminaService {
  LaminaResponse createLamina(Long albumId, LaminaRequest request);
  List<LaminaResponse> getLaminas(Long albumId);
  LaminaResponse updateLamina(Long albumId, Long laminaId, LaminaRequest request);
  void deleteLamina(Long albumId, Long laminaId);
  List<LaminaResponse> bulkUpsert(Long albumId, List<LaminaRequest> requests);
  List<FaltanteResponse> getFaltantes(Long albumId);
  List<LaminaResponse> getRepetidas(Long albumId);
  FileUploadResponse uploadFoto(Long albumId, Long laminaId, MultipartFile file);
}
