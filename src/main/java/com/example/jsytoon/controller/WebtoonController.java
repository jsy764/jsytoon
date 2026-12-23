package com.example.jsytoon.controller;

import com.example.jsytoon.dto.EpisodeDTO;
import com.example.jsytoon.dto.WebtoonDTO;
import com.example.jsytoon.service.EpisodeService;
import com.example.jsytoon.service.WebtoonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/webtoon")
@RequiredArgsConstructor
public class WebtoonController {

    private final WebtoonService webtoonService;
    private final EpisodeService episodeService;

    @GetMapping("/registration")
    public String registration(WebtoonDTO webtoonDTO, Model model){
        model.addAttribute("webtoonDTO", webtoonDTO);
        return "webtoonReg";
    }

    @PostMapping("/registration")
    public String registration(@ModelAttribute WebtoonDTO webtoonDTO) throws IOException {
        webtoonService.save(webtoonDTO);
        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model){
        WebtoonDTO webtoonDTO = webtoonService.findById(id);
        List<EpisodeDTO> episodeDTOList = episodeService.list(id);
        model.addAttribute("webtoonDTO", webtoonDTO);
        model.addAttribute("episodeDTO", episodeDTOList);
        return "detail";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        WebtoonDTO webtoonDTO = webtoonService.findById(id);
        model.addAttribute("webtoonDTO", webtoonDTO);
        return "webtoonUpdate";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, WebtoonDTO webtoonDTO) throws IOException {
        webtoonService.update(webtoonDTO);
        return "redirect:/webtoon/" + id;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        webtoonService.delete(id);
        return "redirect:/";
    }
}
