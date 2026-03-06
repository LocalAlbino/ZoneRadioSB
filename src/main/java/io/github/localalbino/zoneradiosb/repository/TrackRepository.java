package io.github.localalbino.zoneradiosb.repository;

import io.github.localalbino.zoneradiosb.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackRepository extends JpaRepository<Track, Integer> {
}
