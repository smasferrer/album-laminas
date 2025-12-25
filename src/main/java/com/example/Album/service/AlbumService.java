package com.example.Album.service;

import com.example.Album.dto.AlbumRequest;
import com.example.Album.dto.AlbumResponse;
import java.util.List;

public interface AlbumService {
  AlbumResponse createAlbum(AlbumRequest request);
  List<AlbumResponse> getAllAlbums();
  AlbumResponse getAlbum(Long albumId);
  AlbumResponse updateAlbum(Long albumId, AlbumRequest request);

  void deleteAlbum(Long albumId);
}
