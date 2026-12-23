package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Comment;
import com.example.jsytoon.entity.Member;
import com.example.jsytoon.entity.Unlike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnlikeRepository extends JpaRepository<Unlike, Long> {
    Long countByCommentId(Long id);

    boolean existsByMemberAndComment(Member member, Comment comment);

    void deleteByMemberAndComment(Member member, Comment comment);
}
