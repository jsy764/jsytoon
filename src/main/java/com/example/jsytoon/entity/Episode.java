package com.example.jsytoon.entity;

import com.example.jsytoon.dto.EpisodeDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Episode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private int episodeNumber;

    @Column
    private String authorContent;

    @Column
    private LocalDate createAt;

    @Column
    private int fileAttached;

    @ManyToOne
    private Webtoon webtoon;

    @OneToMany(mappedBy = "episode", cascade = CascadeType.REMOVE, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<EpisodeFile> episodeFileList = new ArrayList<>();

    public static Episode toSave(EpisodeDTO episodeDTO, Webtoon webtoon, int nextEpisodeNumber) {
        Episode episode = new Episode();
        episode.setAuthorContent(episodeDTO.getAuthorContent());
        episode.setCreateAt(LocalDate.now());
        episode.setWebtoon(webtoon);
        episode.setFileAttached(0);
        episode.setEpisodeNumber(nextEpisodeNumber);
        return episode;
    }

    public static Episode toSaveFile(EpisodeDTO episodeDTO, Webtoon webtoon, int nextEpisodeNumber) {
        Episode episode = new Episode();
        episode.setAuthorContent(episodeDTO.getAuthorContent());
        episode.setCreateAt(LocalDate.now());
        episode.setWebtoon(webtoon);
        episode.setFileAttached(1);
        episode.setEpisodeNumber(nextEpisodeNumber);
        return episode;
    }

    public static Episode toUpdate(EpisodeDTO episodeDTO, Webtoon webtoon, Episode episode) {
        episode.setId(episodeDTO.getId());
        episode.setEpisodeNumber(episode.getEpisodeNumber());
        episode.setAuthorContent(episodeDTO.getAuthorContent());
        episode.setFileAttached(0);
        episode.setCreateAt(episode.getCreateAt());
        episode.setWebtoon(webtoon);
        return episode;
    }

    public static Episode toUpdateFile(EpisodeDTO episodeDTO, Webtoon webtoon, Episode episode) {
        episode.setId(episodeDTO.getId());
        episode.setEpisodeNumber(episode.getEpisodeNumber());
        episode.setAuthorContent(episodeDTO.getAuthorContent());
        episode.setFileAttached(1);
        episode.setCreateAt(episode.getCreateAt());
        episode.setWebtoon(webtoon);
        return episode;
    }
}
