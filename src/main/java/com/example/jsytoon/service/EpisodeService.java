package com.example.jsytoon.service;

import com.example.jsytoon.dto.EpisodeDTO;
import com.example.jsytoon.entity.Episode;
import com.example.jsytoon.entity.EpisodeFile;
import com.example.jsytoon.entity.Webtoon;
import com.example.jsytoon.repository.EpisodeFileRepository;
import com.example.jsytoon.repository.EpisodeRepository;
import com.example.jsytoon.repository.WebtoonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EpisodeService {

    private final WebtoonRepository webtoonRepository;

    private final EpisodeRepository episodeRepository;

    private final EpisodeFileRepository episodeFileRepository;

    public void save(EpisodeDTO episodeDTO, Long id) throws IOException {
        if(episodeDTO.getImages().isEmpty()) {
            Webtoon webtoon = webtoonRepository.findById(id).get();
            Integer episodeNumber = episodeRepository.findByEpisodeNumber(webtoon);
            int nextEpisodeNumber = episodeNumber == null ? 1 : episodeNumber + 1;
            Episode episode = Episode.toSave(episodeDTO, webtoon, nextEpisodeNumber);
            episodeRepository.save(episode);
        } else {
            Webtoon webtoon = webtoonRepository.findById(id).get();
            Integer episodeNumber = episodeRepository.findByEpisodeNumber(webtoon);
            int nextEpisodeNumber = episodeNumber == null ? 1 : episodeNumber + 1;
            Episode episode = Episode.toSaveFile(episodeDTO, webtoon, nextEpisodeNumber);
            episodeRepository.save(episode);
//            Long episodeId = episodeRepository.save(episode).getId();
//            Episode ep = episodeRepository.findById(episodeId).get();
            int order = 1;
            for(MultipartFile image: episodeDTO.getImages()){
                String originalFileName = image.getOriginalFilename();
                String storedFileName = System.currentTimeMillis() + "_" + originalFileName;
                String savePath = "C:/springboot_img/" + storedFileName;
                image.transferTo(new File(savePath));
                EpisodeFile episodeFile = EpisodeFile.toEpisodeFile(episode, originalFileName, storedFileName);
                episodeFile.setFileOrder(order++);
                episodeFileRepository.save(episodeFile);
            }
        }
    }

    public List<EpisodeDTO> list(Long id) {
        Webtoon webtoon = webtoonRepository.findById(id).get();
        List<Episode> episodeList = episodeRepository.findByWebtoon(webtoon);
        List<EpisodeDTO> episodeDTOList = new ArrayList<>();
        for(Episode episode: episodeList){
            episodeDTOList.add(EpisodeDTO.toEpisodeDTO(episode));
        }
        return episodeDTOList;
    }

    public EpisodeDTO findById(Long id) {
        Episode episode = episodeRepository.findById(id).get();
        EpisodeDTO episodeDTO = EpisodeDTO.toEpisodeDTO(episode);
        return episodeDTO;
    }

    public Long findByPreviousId(Long id) {
        Episode episode = episodeRepository.findById(id).get();
        episode = episodeRepository.findByWebtoonAndEpisodeNumber(episode.getWebtoon(), episode.getEpisodeNumber() - 1);
        if(episode == null){
            return null;
        }
        EpisodeDTO episodeDTO = EpisodeDTO.toEpisodeDTO(episode);
        return episodeDTO.getId();
    }

    public Long findByNextId(Long id) {
        Episode episode = episodeRepository.findById(id).get();
        episode = episodeRepository.findByWebtoonAndEpisodeNumber(episode.getWebtoon(), episode.getEpisodeNumber() + 1);
        if(episode == null){
            return null;
        }
        EpisodeDTO episodeDTO = EpisodeDTO.toEpisodeDTO(episode);
        return episodeDTO.getId();
    }

    public void delete(Long id) {
        Episode episode = episodeRepository.findById(id).get();
        List<EpisodeFile> episodeFileList = episodeFileRepository.findByEpisode(episode);
        for(EpisodeFile episodeFile : episodeFileList){
            String savePath = "C:/springboot_img/" + episodeFile.getStoredFileName();
            File file = new File(savePath);

            if(file.exists()){
                file.delete();
            }
        }
        episodeRepository.delete(episode);
    }

    public void update(Long id, EpisodeDTO episodeDTO) throws IOException {
        Episode episode = episodeRepository.findById(id).get();
        System.out.println("조회 직후 회차: " + episode.getEpisodeNumber());

        if(episodeDTO.getImages().stream().allMatch(MultipartFile::isEmpty)){
            Webtoon webtoon = webtoonRepository.findById(episodeDTO.getWebtoonId()).get();
            episode = Episode.toUpdate(episodeDTO, webtoon, episode);
            episodeRepository.save(episode);
        } else {
            Webtoon webtoon = webtoonRepository.findById(episodeDTO.getWebtoonId()).get();
            episode = Episode.toUpdateFile(episodeDTO, webtoon, episode);

            List<EpisodeFile> oldFiles = episodeFileRepository.findByEpisode(episode);

            for(EpisodeFile oldFile: oldFiles){
                String savePath = "C:/springboot_img/" + oldFile.getStoredFileName();
                File file = new File(savePath);
                if(file.exists()){
                    file.delete();
                }
            }

            episodeFileRepository.deleteAll(oldFiles);

            episodeRepository.save(episode);
            int order = 1;
            for(MultipartFile image: episodeDTO.getImages()){
                String originalFileName = image.getOriginalFilename();
                String storedFileName = System.currentTimeMillis() + "_" + originalFileName;
                String savePath = "C:/springboot_img/" + storedFileName;
                image.transferTo(new File(savePath));
                EpisodeFile episodeFile = EpisodeFile.toEpisodeFile(episode, originalFileName, storedFileName);
                episodeFile.setFileOrder(order++);
                episodeFileRepository.save(episodeFile);
            }
        }
    }
}
