package com.example.Album.repository;

import com.example.Album.entity.EstadoLamina;
import com.example.Album.entity.Lamina;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaminaRepository extends JpaRepository<Lamina, Long> {
  boolean existsByAlbumIdAndNumero(Long albumId, Integer numero);
  Optional<Lamina> findByAlbumIdAndId(Long albumId, Long laminaId);
  Optional<Lamina> findByAlbumIdAndNumero(Long albumId, Integer numero);
  List<Lamina> findByAlbumId(Long albumId);
  List<Lamina> findByAlbumIdAndEstado(Long albumId, EstadoLamina estado);
}
