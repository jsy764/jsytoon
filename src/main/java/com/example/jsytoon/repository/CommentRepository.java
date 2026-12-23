package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    Long countByEpisodeId(Long id);

    List<Comment> findByEpisodeId(Long id);
}
