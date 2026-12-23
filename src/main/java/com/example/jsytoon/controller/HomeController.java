package com.example.jsytoon.controller;

import com.example.jsytoon.dto.WebtoonDTO;
import com.example.jsytoon.service.WebtoonService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final WebtoonService webtoonService;
    private final HttpSession httpSession;

    @GetMapping("/")
    public String jsytoon(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "jsytoon";
    }

    @GetMapping("/logout/")
    public String logout(HttpSession session){
        httpSession.invalidate();
        return "redirect:/";
    }

    @GetMapping("/entire")
    public String entire(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "jsytoon";
    }

    @GetMapping("/monday")
    public String monday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "monday";
    }

    @GetMapping("/tuesday")
    public String tuseday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "tuesday";
    }

    @GetMapping("/wednesday")
    public String wednesday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "wednesday";
    }

    @GetMapping("/thursday")
    public String thursday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "thursday";
    }

    @GetMapping("/friday")
    public String friday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "friday";
    }

    @GetMapping("/saturday")
    public String saturday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "saturday";
    }

    @GetMapping("/sunday")
    public String sunday(Model model){
        List<WebtoonDTO> webtoonDTOList = webtoonService.list();
        model.addAttribute("webtoonDTO", webtoonDTOList);
        return "sunday";
    }
}
