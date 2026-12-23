package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Webtoon;
import com.example.jsytoon.entity.WebtoonFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WebtoonFileRepository extends JpaRepository<WebtoonFile, Long> {

    WebtoonFile findByWebtoon(Webtoon webtoon);
}
