package com.example.jsytoon.controller;

import com.example.jsytoon.dto.CommentDTO;
import com.example.jsytoon.dto.MemberDTO;
import com.example.jsytoon.entity.Member;
import com.example.jsytoon.service.CommentService;
import com.example.jsytoon.service.MemberService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.nio.file.AccessDeniedException;
import java.security.Principal;
import java.util.zip.DataFormatException;

@Controller
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {

    private final MemberService memberService;

    private final CommentService commentService;

    @PostMapping("/registration/{id}")
    public String registration(@PathVariable Long id, CommentDTO commentDTO, Principal principal) throws EntityNotFoundException {

//        System.out.println("principal : " + principal);
//        if(principal == null){
//            return "redirect:/login/";
//        }

        MemberDTO memberDTO = memberService.getMember(principal.getName());
        commentService.save(memberDTO, commentDTO, id);
        return "redirect:/episode/detail/" + id;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, CommentDTO commentDTO, Principal principal, Model model){
        if(principal == null){
            return "redirect:/login/";
        }

        String username = principal.getName();
        commentDTO = commentService.findById(id);
        if(commentDTO.getUsername().equals(username)){
            commentService.delete(id);
        }

        return "redirect:/episode/detail/" + commentDTO.getEpisodeId();
    }

    @PostMapping("/like/{id}")
    public String like(@PathVariable Long id, Principal principal, Model model){
        CommentDTO commentDTO = commentService.findById(id);
        String username = principal.getName();
        commentService.like(commentDTO, username);
        return "redirect:/episode/detail/" + commentDTO.getEpisodeId();
    }

    @PostMapping("/unlike/{id}")
    public String unlike(@PathVariable Long id, Principal principal, Model model){
        CommentDTO commentDTO = commentService.findById(id);
        String username = principal.getName();
        commentService.unlike(commentDTO, username);
        return "redirect:/episode/detail/" + commentDTO.getEpisodeId();
    }
}
