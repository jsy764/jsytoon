package com.example.jsytoon.repository;

import com.example.jsytoon.entity.Comment;
import com.example.jsytoon.entity.Like;
import com.example.jsytoon.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, Long> {
    boolean existsByMemberAndComment(Member member, Comment comment);

    long countByCommentId(Long id);

    void deleteByMemberAndComment(Member member, Comment comment);
}
