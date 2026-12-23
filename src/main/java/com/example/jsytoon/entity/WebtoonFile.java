package com.example.jsytoon.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "webtoonFile")
public class WebtoonFile{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String originalFileName;

    @Column
    private String storedFileName;

    @OneToOne(mappedBy = "webtoonFile")
    private Webtoon webtoon;

    public static WebtoonFile toWebtoonFile(Webtoon webtoon, String originalFileName, String storedFileName){
        WebtoonFile webtoonFile = new WebtoonFile();
        webtoonFile.setOriginalFileName(originalFileName);
        webtoonFile.setStoredFileName(storedFileName);
        webtoonFile.setWebtoon(webtoon);
        return webtoonFile;
    }
}
