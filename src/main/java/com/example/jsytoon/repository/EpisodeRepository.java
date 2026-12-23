package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Episode;
import com.example.jsytoon.entity.Webtoon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {
    @Query("SELECT Max(e.episodeNumber) from Episode e WHERE e.webtoon = :webtoon")
    Integer findByEpisodeNumber(@Param("webtoon") Webtoon webtoon);

    List<Episode> findByWebtoon(Webtoon webtoon);

    Episode findByWebtoonAndEpisodeNumber(Webtoon webtoon, int episodeNumber);
}
