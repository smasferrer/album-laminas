package com.example.Album.service.impl;

import com.example.Album.dto.AlbumRequest;
import com.example.Album.dto.AlbumResponse;
import com.example.Album.entity.Album;
import com.example.Album.exception.ResourceNotFoundException;
import com.example.Album.repository.AlbumRepository;
import com.example.Album.service.AlbumService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AlbumServiceImpl implements AlbumService {

  private final AlbumRepository albumRepository;

  public AlbumServiceImpl(AlbumRepository albumRepository) {
    this.albumRepository = albumRepository;
  }

  @Override
  public AlbumResponse createAlbum(AlbumRequest request) {
    Album album = new Album();
    album.setNombre(request.getNombre());
    album.setDescripcion(request.getDescripcion());
    album.setTotalLaminas(request.getTotalLaminas());
    Album saved = albumRepository.save(album);
    return toResponse(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<AlbumResponse> getAllAlbums() {
    return albumRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
  }

  @Override
  @Transactional(readOnly = true)
  public AlbumResponse getAlbum(Long albumId) {
    return toResponse(findAlbumOrThrow(albumId));
  }

  @Override
  public AlbumResponse updateAlbum(Long albumId, AlbumRequest request) {
    Album album = findAlbumOrThrow(albumId);
    album.setNombre(request.getNombre());
    album.setDescripcion(request.getDescripcion());
    album.setTotalLaminas(request.getTotalLaminas());
    return toResponse(albumRepository.save(album));
  }

  @Override
  public void deleteAlbum(Long albumId) {
    Album album = findAlbumOrThrow(albumId);
    albumRepository.delete(album);
  }

  private Album findAlbumOrThrow(Long albumId) {
    return albumRepository
        .findById(albumId)
        .orElseThrow(() -> new ResourceNotFoundException("Álbum no encontrado: " + albumId));
  }

  private AlbumResponse toResponse(Album album) {
    return new AlbumResponse(
        album.getId(), album.getNombre(), album.getDescripcion(), album.getTotalLaminas());
  }
}
