package com.example.jsytoon.dto;

import com.example.jsytoon.entity.Episode;
import com.example.jsytoon.entity.EpisodeFile;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
public class EpisodeDTO {
    private Long id;
    private String authorContent;
    private LocalDate createAt;
    private int episodeNumber;
    private String webtoonTitle;
    private Long webtoonId;
    private List<MultipartFile> images;
    private List<String> originalFileName;
    private List<String> storedFileName;
    private int fileAttached;

    public static EpisodeDTO toEpisodeDTO(Episode episode) {
        EpisodeDTO episodeDTO = new EpisodeDTO();
        episodeDTO.setId(episode.getId());
        episodeDTO.setAuthorContent(episode.getAuthorContent());
        episodeDTO.setEpisodeNumber(episode.getEpisodeNumber());
        episodeDTO.setCreateAt(episode.getCreateAt());
        episodeDTO.setWebtoonTitle(episode.getWebtoon().getTitle());
        episodeDTO.setWebtoonId(episode.getWebtoon().getId());
        if(episode.getFileAttached() == 0){
            episodeDTO.setFileAttached(episode.getFileAttached());
        } else {
            List<String> originalFileNameList = new ArrayList<>();
            List<String> storedFileNameList = new ArrayList<>();
            episodeDTO.setFileAttached(episode.getFileAttached());
            for(EpisodeFile epFile: episode.getEpisodeFileList().stream()
                    .sorted(Comparator
                            .comparing(EpisodeFile::getFileOrder,
                                    Comparator.nullsLast(Comparator.naturalOrder()))
                            .thenComparing(EpisodeFile::getId))
                    .toList()){
                originalFileNameList.add(epFile.getOriginalFileName());
                storedFileNameList.add(epFile.getStoredFileName());
            }
            episodeDTO.setOriginalFileName(originalFileNameList);
            episodeDTO.setStoredFileName(storedFileNameList);
        }
        return episodeDTO;
    }
}
