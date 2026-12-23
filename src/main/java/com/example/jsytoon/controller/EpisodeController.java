package com.example.jsytoon.controller;

import com.example.jsytoon.dto.CommentDTO;
import com.example.jsytoon.dto.EpisodeDTO;
import com.example.jsytoon.dto.WebtoonDTO;
import com.example.jsytoon.entity.Episode;
import com.example.jsytoon.service.CommentService;
import com.example.jsytoon.service.EpisodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/episode")
public class EpisodeController {

    private final EpisodeService episodeService;
    private final CommentService commentService;

    @GetMapping("/registration/{id}")
    public String registration(EpisodeDTO episodeDTO, WebtoonDTO webtoonDTO, Model model){
        model.addAttribute("episodeDTO", episodeDTO);
        model.addAttribute("webtoonDTO", webtoonDTO);
        return "episodeReg";
    }

    @PostMapping("/registration/{id}")
    public String registration(EpisodeDTO episodeDTO, WebtoonDTO webtoonDTO, @RequestParam("id") Long id) throws IOException {
        webtoonDTO.setId(id);
        episodeService.save(episodeDTO, id);
        return "redirect:/webtoon/" + webtoonDTO.getId();
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, CommentDTO commentDTO, Model model, Principal principal){
        EpisodeDTO episodeDTO = episodeService.findById(id);
        Long previousId = episodeService.findByPreviousId(id);
        Long nextId = episodeService.findByNextId(id);
        String username = principal != null ? principal.getName() : null;
        List<CommentDTO> commentDTOList = commentService.list(id, username);
        model.addAttribute("episodeDTO", episodeDTO);
        model.addAttribute("previousId", previousId);
        model.addAttribute("nextId", nextId);
        model.addAttribute("commentDTO", commentDTO);
        model.addAttribute("commentDTOList", commentDTOList);
        model.addAttribute("commentCount", commentService.count(id));
        model.addAttribute("username", username);
        return "epDetail";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model){
        EpisodeDTO episodeDTO = episodeService.findById(id);
        model.addAttribute("episodeDTO", episodeDTO);
        return "episodeUpdate";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestParam("webtoonId") Long webtoonId, EpisodeDTO episodeDTO) throws IOException {
        episodeService.update(id, episodeDTO);
        return "redirect:/webtoon/" + webtoonId;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        EpisodeDTO episodeDTO = episodeService.findById(id);
        Long webtoonId = episodeDTO.getWebtoonId();
        episodeService.delete(id);
        return "redirect:/webtoon/" + webtoonId;
    }
}
