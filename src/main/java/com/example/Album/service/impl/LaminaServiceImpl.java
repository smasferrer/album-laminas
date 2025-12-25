package com.example.Album.service.impl;

import com.example.Album.dto.FaltanteResponse;
import com.example.Album.dto.FileUploadResponse;
import com.example.Album.dto.LaminaRequest;
import com.example.Album.dto.LaminaResponse;
import com.example.Album.entity.Album;
import com.example.Album.entity.EstadoLamina;
import com.example.Album.entity.Lamina;
import com.example.Album.exception.BusinessValidationException;
import com.example.Album.exception.ConflictException;
import com.example.Album.exception.ResourceNotFoundException;
import com.example.Album.repository.AlbumRepository;
import com.example.Album.repository.LaminaRepository;
import com.example.Album.service.LaminaService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional
public class LaminaServiceImpl implements LaminaService {

  private final AlbumRepository albumRepository;
  private final LaminaRepository laminaRepository;
  private final String uploadDir;

  public LaminaServiceImpl(
      AlbumRepository albumRepository,
      LaminaRepository laminaRepository,
      @Value("${app.upload.dir:uploads}") String uploadDir) {
    this.albumRepository = albumRepository;
    this.laminaRepository = laminaRepository;
    this.uploadDir = uploadDir;
  }

  @Override
  public LaminaResponse createLamina(Long albumId, LaminaRequest request) {
    Album album = getAlbumOrThrow(albumId);
    validateNumeroInAlbum(album, request.getNumero());
    if (laminaRepository.existsByAlbumIdAndNumero(albumId, request.getNumero())) {
      throw new ConflictException("Ya existe una lámina con ese número en el álbum");
    }

    Lamina lamina = buildOrUpdateLamina(new Lamina(), album, request);
    lamina.setNumero(request.getNumero());
    Lamina saved = laminaRepository.save(lamina);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<LaminaResponse> getLaminas(Long albumId) {
    ensureAlbumExists(albumId);
    return laminaRepository.findByAlbumId(albumId).stream()
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  public LaminaResponse updateLamina(Long albumId, Long laminaId, LaminaRequest request) {
    Album album = getAlbumOrThrow(albumId);
    Lamina lamina = getLaminaOrThrow(albumId, laminaId);
    validateNumeroInAlbum(album, request.getNumero());

    if (!lamina.getNumero().equals(request.getNumero())) {
      Optional<Lamina> existing =
          laminaRepository.findByAlbumIdAndNumero(albumId, request.getNumero());
      if (existing.isPresent() && !existing.get().getId().equals(laminaId)) {
        throw new ConflictException("Ya existe una lámina con ese número en el álbum");
      }
      lamina.setNumero(request.getNumero());
    }

    Lamina updated = buildOrUpdateLamina(lamina, album, request);
    return toResponse(laminaRepository.save(updated));
  }

  @Override
  public void deleteLamina(Long albumId, Long laminaId) {
    Lamina lamina = getLaminaOrThrow(albumId, laminaId);
    laminaRepository.delete(lamina);
  }

  @Override
  public List<LaminaResponse> bulkUpsert(Long albumId, List<LaminaRequest> requests) {
    Album album = getAlbumOrThrow(albumId);
    if (requests == null || requests.isEmpty()) {
      throw new BusinessValidationException("Debe enviar al menos una lámina");
    }
    Map<Integer, Lamina> existing =
        laminaRepository.findByAlbumId(albumId).stream()
            .collect(
                Collectors.toMap(
                    Lamina::getNumero, lamina -> lamina, (left, right) -> left, HashMap::new));
    List<LaminaResponse> responses = new ArrayList<>();
    for (LaminaRequest request : requests) {
      validateNumeroInAlbum(album, request.getNumero());
      Lamina lamina = existing.get(request.getNumero());
      if (lamina == null) {
        lamina = new Lamina();
        lamina.setAlbum(album);
        lamina.setNumero(request.getNumero());
      }
      lamina = buildOrUpdateLamina(lamina, album, request);
      Lamina saved = laminaRepository.save(lamina);
      existing.put(saved.getNumero(), saved);
      responses.add(toResponse(saved));
    }
    return responses;
  }

  @Override
  @Transactional(readOnly = true)
  public List<FaltanteResponse> getFaltantes(Long albumId) {
    Album album = getAlbumOrThrow(albumId);
    Map<Integer, EstadoLamina> estadoPorNumero = new HashMap<>();
    laminaRepository.findByAlbumId(albumId).forEach(l -> estadoPorNumero.put(l.getNumero(), l.getEstado()));
    List<FaltanteResponse> faltantes = new ArrayList<>();
    for (int numero = 1; numero <= album.getTotalLaminas(); numero++) {
      EstadoLamina estado = estadoPorNumero.get(numero);
      if (estado == null || estado != EstadoLamina.PEGADA) {
        faltantes.add(new FaltanteResponse(numero, EstadoLamina.FALTANTE.name()));
      }
    }
    return faltantes;
  }

  @Override
  @Transactional(readOnly = true)
  public List<LaminaResponse> getRepetidas(Long albumId) {
    ensureAlbumExists(albumId);
    return laminaRepository.findByAlbumIdAndEstado(albumId, EstadoLamina.REPETIDA).stream()
        .filter(l -> l.getCantidadRepetidas() != null && l.getCantidadRepetidas() > 0)
        .map(this::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  public FileUploadResponse uploadFoto(Long albumId, Long laminaId, MultipartFile file) {
    if (file == null || file.isEmpty()) {
      throw new BusinessValidationException("El archivo de la foto es obligatorio");
    }
    getAlbumOrThrow(albumId);
    Lamina lamina = getLaminaOrThrow(albumId, laminaId);
    String originalName = file.getOriginalFilename();
    String extension = "";
    if (originalName != null && originalName.contains(".")) {
      extension = originalName.substring(originalName.lastIndexOf('.'));
    }
    String cleanExtension = extension.replaceAll("[^a-zA-Z0-9.]", "");
    String filename = "lamina-" + laminaId + "-" + Instant.now().toEpochMilli() + cleanExtension;
    Path relativeDir = Paths.get(uploadDir, "album-" + albumId);
    Path targetDir = relativeDir.toAbsolutePath().normalize();
    try {
      Files.createDirectories(targetDir);
      Path targetFile = targetDir.resolve(filename);
      file.transferTo(targetFile);
    } catch (IOException ex) {
      throw new BusinessValidationException("No se pudo guardar la foto: " + ex.getMessage());
    }
    String relativePath =
        Paths.get(uploadDir, "album-" + albumId, filename).toString().replace("\\", "/");
    lamina.setFotoUrl(relativePath);
    laminaRepository.save(lamina);
    return new FileUploadResponse(lamina.getId(), relativePath);
  }

  private Lamina buildOrUpdateLamina(Lamina lamina, Album album, LaminaRequest request) {
    lamina.setAlbum(album);
    lamina.setNombre(request.getNombre());
    lamina.setEstado(request.getEstado());
    lamina.setCantidadRepetidas(
        normalizeCantidadRepetidas(request.getEstado(), request.getCantidadRepetidas()));
    if (request.getFotoUrl() != null) {
      lamina.setFotoUrl(request.getFotoUrl());
    }
    return lamina;
  }

  private int normalizeCantidadRepetidas(EstadoLamina estado, Integer cantidad) {
    if (estado == EstadoLamina.REPETIDA) {
      if (cantidad == null || cantidad < 1) {
        throw new BusinessValidationException(
            "Las láminas repetidas deben indicar una cantidad mayor o igual a 1");
      }
      return cantidad;
    }
    if (cantidad != null && cantidad > 0) {
      throw new BusinessValidationException(
          "La cantidad de repetidas debe ser 0 cuando el estado no es REPETIDA");
    }
    return 0;
  }

  private void validateNumeroInAlbum(Album album, Integer numero) {
    if (numero == null
        || numero < 1
        || album.getTotalLaminas() == null
        || numero > album.getTotalLaminas()) {
      throw new BusinessValidationException(
          "El número de lámina debe estar entre 1 y " + album.getTotalLaminas());
    }
  }

  private Album getAlbumOrThrow(Long albumId) {
    return albumRepository
        .findById(albumId)
        .orElseThrow(() -> new ResourceNotFoundException("Álbum no encontrado: " + albumId));
  }

  private void ensureAlbumExists(Long albumId) {
    if (!albumRepository.existsById(albumId)) {
      throw new ResourceNotFoundException("Álbum no encontrado: " + albumId);
    }
  }

  private Lamina getLaminaOrThrow(Long albumId, Long laminaId) {
    return laminaRepository
        .findByAlbumIdAndId(albumId, laminaId)
        .orElseThrow(
            () ->
                new ResourceNotFoundException(
                    "Lámina no encontrada: " + laminaId + " en álbum " + albumId));
  }

  private LaminaResponse toResponse(Lamina lamina) {
    return new LaminaResponse(
        lamina.getId(),
        lamina.getAlbum().getId(),
        lamina.getNumero(),
        lamina.getNombre(),
        lamina.getEstado(),
        lamina.getCantidadRepetidas(),
        lamina.getFotoUrl());
  }
}
