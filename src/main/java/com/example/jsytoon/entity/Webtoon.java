package com.example.jsytoon.entity;

import com.example.jsytoon.dto.WebtoonDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="webtoon")
public class Webtoon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String day;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private String content;

    @Column
    private LocalDate createAt;

    @Column
    private int fileAttached;

    @OneToOne
    private WebtoonFile webtoonFile;

    public static Webtoon toSaveWebtoon(WebtoonDTO webtoonDTO) {
        Webtoon webtoon = new Webtoon();
        webtoon.setTitle(webtoonDTO.getTitle());
        webtoon.setAuthor(webtoonDTO.getAuthor());
        webtoon.setDay(webtoonDTO.getDay());
        webtoon.setGenre(webtoonDTO.getGenre());
        webtoon.setContent(webtoonDTO.getContent());
        webtoon.setCreateAt(LocalDate.now());
        webtoon.setFileAttached(0);
        return webtoon;
    }

    public static Webtoon toSaveWebtoonFile(WebtoonDTO webtoonDTO) {
        Webtoon webtoon = new Webtoon();
        webtoon.setTitle(webtoonDTO.getTitle());
        webtoon.setAuthor(webtoonDTO.getAuthor());
        webtoon.setDay(webtoonDTO.getDay());
        webtoon.setGenre(webtoonDTO.getGenre());
        webtoon.setContent(webtoonDTO.getContent());
        webtoon.setCreateAt(LocalDate.now());
        webtoon.setFileAttached(1);
        return webtoon;
    }

    public static Webtoon toUpdateWebtoon(WebtoonDTO webtoonDTO, Webtoon webtoon) {
        webtoon.setId(webtoonDTO.getId());
        webtoon.setTitle(webtoonDTO.getTitle());
        webtoon.setAuthor(webtoonDTO.getAuthor());
        webtoon.setDay(webtoonDTO.getDay());
        webtoon.setGenre(webtoonDTO.getGenre());
        webtoon.setContent(webtoonDTO.getContent());
        webtoon.setCreateAt(LocalDate.now());
        webtoon.setFileAttached(0);
        return webtoon;
    }

    public static Webtoon toUpdateWebtoonFile(WebtoonDTO webtoonDTO, Webtoon webtoon) {
        webtoon.setId(webtoonDTO.getId());
        webtoon.setTitle(webtoonDTO.getTitle());
        webtoon.setAuthor(webtoonDTO.getAuthor());
        webtoon.setDay(webtoonDTO.getDay());
        webtoon.setGenre(webtoonDTO.getGenre());
        webtoon.setContent(webtoonDTO.getContent());
        webtoon.setCreateAt(LocalDate.now());
        webtoon.setFileAttached(1);
        return webtoon;
    }
}
