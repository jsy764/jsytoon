package com.example.jsytoon.dto;

import com.example.jsytoon.entity.Webtoon;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Getter
@Setter
public class WebtoonDTO {
    private Long id;
    private String title;
    private String author;
    private String day;
    private String genre;
    private String content;
    private MultipartFile image;
    private String originalFileName;
    private String storedFileName;
    private int fileAttached;

    public static WebtoonDTO toWebtoonDTO(Webtoon webtoon) {
        WebtoonDTO webtoonDTO = new WebtoonDTO();
        webtoonDTO.setId(webtoon.getId());
        webtoonDTO.setTitle(webtoon.getTitle());
        webtoonDTO.setAuthor(webtoon.getAuthor());
        webtoonDTO.setDay(webtoon.getDay());
        webtoonDTO.setGenre(webtoon.getGenre());
        webtoonDTO.setContent(webtoon.getContent());
        if(webtoon.getFileAttached() == 0){
            webtoonDTO.setFileAttached(webtoon.getFileAttached());
        } else {
            webtoonDTO.setFileAttached(webtoon.getFileAttached());
            webtoonDTO.setOriginalFileName(webtoon.getWebtoonFile().getOriginalFileName());
            webtoonDTO.setStoredFileName(webtoon.getWebtoonFile().getStoredFileName());
        }
        return webtoonDTO;
    }
}
