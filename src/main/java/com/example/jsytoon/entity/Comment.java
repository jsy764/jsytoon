package com.example.jsytoon.entity;

import com.example.jsytoon.dto.CommentDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="comment")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String content;

    @Column
    private LocalDateTime createAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "episode_id")
    private Episode episode;

    public static Comment toSaveComment(CommentDTO commentDTO, Member member, Episode episode) {
        Comment comment = new Comment();
        comment.setContent(commentDTO.getContent());
        comment.setCreateAt(LocalDateTime.now());
        comment.setMember(member);
        comment.setEpisode(episode);
        return comment;
    }
}
