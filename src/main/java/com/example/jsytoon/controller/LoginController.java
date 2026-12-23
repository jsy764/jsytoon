package com.example.jsytoon.controller;

import com.example.jsytoon.dto.MemberDTO;
import com.example.jsytoon.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final MemberService memberService;

    @GetMapping("/")
    public String login(MemberDTO memberDTO, Model model){
        model.addAttribute("memberDTO", memberDTO);
        return "login";
    }

//    @PostMapping("/")
//    public String login(MemberDTO memberDTO, HttpSession httpSession){
//        MemberDTO login = memberService.login(memberDTO);
//        if(login != null){
//            httpSession.setAttribute("login", login.getUsername());
//            httpSession.setAttribute("role", login.getRole());
//            return "redirect:/";
//        } else {
//            return "login";
//        }
//    }
}
