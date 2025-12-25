package com.example.Album.controller;

import com.example.Album.dto.AlbumRequest;
import com.example.Album.dto.AlbumResponse;
import com.example.Album.service.AlbumService;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {

  private final AlbumService albumService;

  public AlbumController(AlbumService albumService) {
    this.albumService = albumService;
  }

  @PostMapping
  public ResponseEntity<AlbumResponse> createAlbum(@Valid @RequestBody AlbumRequest request) {
    return ResponseEntity.status(HttpStatus.CREATED).body(albumService.createAlbum(request));
  }

  @GetMapping
  public List<AlbumResponse> listAlbums() {
    return albumService.getAllAlbums();
  }

  @GetMapping("/{albumId}")
  public AlbumResponse getAlbum(@PathVariable Long albumId) {
    return albumService.getAlbum(albumId);
  }

  @PutMapping("/{albumId}")
  public AlbumResponse updateAlbum(
      @PathVariable Long albumId, @Valid @RequestBody AlbumRequest request) {
    return albumService.updateAlbum(albumId, request);
  }

  @DeleteMapping("/{albumId}")
  public ResponseEntity<Void> deleteAlbum(@PathVariable Long albumId) {
    albumService.deleteAlbum(albumId);
    return ResponseEntity.noContent().build();
  }
}
