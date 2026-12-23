package com.example.jsytoon.service;

import com.example.jsytoon.dto.WebtoonDTO;
import com.example.jsytoon.entity.Webtoon;
import com.example.jsytoon.entity.WebtoonFile;
import com.example.jsytoon.repository.WebtoonFileRepository;
import com.example.jsytoon.repository.WebtoonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WebtoonService {

    private final WebtoonRepository webtoonRepository;
    private final WebtoonFileRepository webtoonFileRepository;

    public void save(WebtoonDTO webtoonDTO) throws IOException {
        if(webtoonDTO.getImage().isEmpty()){
            Webtoon webtoon = Webtoon.toSaveWebtoon(webtoonDTO);
            webtoonRepository.save(webtoon);
        } else {
            /*
            1. DTO에 담긴 파일을 꺼냄
            2. 파일의 이름을 가져옴
            3. 서버 저장용 이름을 만듦 // 839798375892_내사진.jpg
            4. 저장 경로 설정
            5. 해당 경로에 파일 저장
            6. board_table에 해당 데이터 save 처리
            7. board_file_table에 해당 데이터 save 처리
             */
            MultipartFile file = webtoonDTO.getImage();
            String originalFileName = file.getOriginalFilename();
            String storedFileName = System.currentTimeMillis() + "_" + originalFileName;
            String savePath = "C:/springboot_img/" + storedFileName;
            file.transferTo(new File(savePath));
            Webtoon webtoon = Webtoon.toSaveWebtoonFile(webtoonDTO);
            Long id = webtoonRepository.save(webtoon).getId();
            Webtoon wt = webtoonRepository.findById(id).get();
            WebtoonFile webtoonFile = WebtoonFile.toWebtoonFile(wt, originalFileName, storedFileName);
            webtoonFileRepository.save(webtoonFile);
            wt.setWebtoonFile(webtoonFile);
            webtoonRepository.save(wt);
        }
    }

    public List<WebtoonDTO> list() {
        List<Webtoon> webtoonList = webtoonRepository.findAll();
        List<WebtoonDTO> webtoonDTOList = new ArrayList<>();
        for(Webtoon webtoon: webtoonList){
            webtoonDTOList.add(WebtoonDTO.toWebtoonDTO(webtoon));
        }
        return webtoonDTOList;
    }

    public WebtoonDTO findById(Long id) {
        Webtoon webtoon = webtoonRepository.findById(id).get();
        WebtoonDTO webtoonDTO = WebtoonDTO.toWebtoonDTO(webtoon);
        return webtoonDTO;
    }

    @Transactional(rollbackFor = IOException.class)
    public void update(WebtoonDTO webtoonDTO) throws IOException {
        Webtoon webtoon = webtoonRepository.findById(webtoonDTO.getId()).get();
        if(webtoonDTO.getImage().isEmpty()){
            webtoon = Webtoon.toUpdateWebtoon(webtoonDTO, webtoon);
            webtoonRepository.save(webtoon);
        } else {
            /*
            1. DTO에 담긴 파일을 꺼냄
            2. 파일의 이름을 가져옴
            3. 서버 저장용 이름을 만듦 // 839798375892_내사진.jpg
            4. 저장 경로 설정
            5. 해당 경로에 파일 저장
            6. board_table에 해당 데이터 save 처리
            7. board_file_table에 해당 데이터 save 처리
             */
            WebtoonFile oldFile = webtoonFileRepository.findByWebtoon(webtoon);

            String savePath = "C:/springboot_img/" + oldFile.getStoredFileName();
            File file = new File(savePath);
            if(file.exists()){
                file.delete();
            }
            webtoon.setWebtoonFile(null);
            webtoonRepository.saveAndFlush(webtoon);
            webtoonFileRepository.delete(oldFile);

            MultipartFile newFile = webtoonDTO.getImage();
            String originalFileName = newFile.getOriginalFilename();
            String storedFileName = System.currentTimeMillis() + "_" + originalFileName;
            savePath = "C:/springboot_img/" + storedFileName;
            newFile.transferTo(new File(savePath));
            webtoon = Webtoon.toUpdateWebtoonFile(webtoonDTO, webtoon);
//            Long id = webtoonRepository.save(webtoon).getId();
//            Webtoon wt = webtoonRepository.findById(id).get();
            WebtoonFile webtoonFile = WebtoonFile.toWebtoonFile(webtoon, originalFileName, storedFileName);
            webtoonFile = webtoonFileRepository.save(webtoonFile);
            webtoon.setWebtoonFile(webtoonFile);
            webtoonRepository.save(webtoon);
        }
    }

    @Transactional
    public void delete(Long id) {
        Webtoon webtoon = webtoonRepository.findById(id).get();
        WebtoonFile webtoonFile = webtoonFileRepository.findByWebtoon(webtoon);
        webtoon.setWebtoonFile(null);
        webtoonRepository.saveAndFlush(webtoon);
        String savePath = "C:/springboot_img/" + webtoonFile.getStoredFileName();
        File file = new File(savePath);
        if(file.exists()){
            file.delete();
        }
        webtoonFileRepository.delete(webtoonFile);
        webtoonRepository.delete(webtoon);
    }
}
