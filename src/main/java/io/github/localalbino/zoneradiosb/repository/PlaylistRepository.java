package io.github.localalbino.zoneradiosb.repository;

import io.github.localalbino.zoneradiosb.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {
    List<Playlist> findByName(String name);
}
