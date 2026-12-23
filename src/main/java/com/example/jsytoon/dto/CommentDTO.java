package com.example.jsytoon.dto;

import com.example.jsytoon.entity.Comment;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class CommentDTO {
    private Long id;
    private String content;
    private String username;
    private Long episodeId;
    private Long likeCount;
    private Long unlikeCount;
    private boolean liked;
    private boolean unliked;
    private LocalDateTime createAt;

    public static CommentDTO toCommentDTO(Comment comment) {
        CommentDTO commentDTO = new CommentDTO();
        commentDTO.setId(comment.getId());
        commentDTO.setContent(comment.getContent());
        commentDTO.setUsername(comment.getMember().getUsername());
        commentDTO.setEpisodeId(comment.getEpisode().getId());
        commentDTO.setCreateAt(comment.getCreateAt());
        return commentDTO;
    }
}
