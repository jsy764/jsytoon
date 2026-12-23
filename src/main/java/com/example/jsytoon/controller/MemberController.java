package com.example.jsytoon.controller;

import com.example.jsytoon.dto.MemberDTO;
import com.example.jsytoon.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/signUp")
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/")
    public String signUp(MemberDTO memberDTO, Model model){
        model.addAttribute("memberDTO", memberDTO);
        return "signUp";
    }

    @PostMapping("/")
    public String signUp(MemberDTO memberDTO){
        memberService.save(memberDTO);
        return "redirect:/";
    }
}
