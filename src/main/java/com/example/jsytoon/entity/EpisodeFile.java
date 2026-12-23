package com.example.jsytoon.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table
public class EpisodeFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String originalFileName;

    @Column
    private String storedFileName;

    @Column(name = "file_order")
    private Integer fileOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "episode_id")
    private Episode episode;

    public static EpisodeFile toEpisodeFile(Episode episode, String originalFileName, String storedFileName) {
        EpisodeFile episodeFile = new EpisodeFile();
        episodeFile.setOriginalFileName(originalFileName);
        episodeFile.setStoredFileName(storedFileName);
        episodeFile.setEpisode(episode);
        return episodeFile;
    }
}