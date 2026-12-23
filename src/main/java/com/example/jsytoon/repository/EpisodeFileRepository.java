package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Episode;
import com.example.jsytoon.entity.EpisodeFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EpisodeFileRepository extends JpaRepository<EpisodeFile, Long> {
    List<EpisodeFile> findByEpisode(Episode episode);
}
