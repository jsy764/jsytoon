package com.example.jsytoon.service;

import com.example.jsytoon.dto.CommentDTO;
import com.example.jsytoon.dto.MemberDTO;
import com.example.jsytoon.entity.*;
import com.example.jsytoon.repository.*;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final MemberRepository memberRepository;
    private final CommentRepository commentRepository;
    private final EpisodeRepository episodeRepository;
    private final LikeRepository likeRepository;
    private final UnlikeRepository unlikeRepository;

    public void save(MemberDTO memberDTO, CommentDTO commentDTO, Long id) {
        Member member = memberRepository.findByUsername(memberDTO.getUsername()).get();
        Episode episode = episodeRepository.findById(id).get();
        Comment comment = Comment.toSaveComment(commentDTO, member, episode);
        commentRepository.save(comment);
    }

    public Long count(Long id) {
        return commentRepository.countByEpisodeId(id);
    }

    public List<CommentDTO> list(Long id, String username) {
        List<Comment> commentList = commentRepository.findByEpisodeId(id);
        List<CommentDTO> commentDTOList = new ArrayList<>();
        Member member = null;
        if(username != null){
            member = memberRepository.findByUsername(username).get();
        }
        for(Comment comment: commentList){
            CommentDTO commentDTO = CommentDTO.toCommentDTO(comment);
            commentDTO.setLikeCount(likeCount(comment.getId()));
            commentDTO.setLiked(liked(member, comment));
            commentDTO.setUnlikeCount(unlikeCount(comment.getId()));
            commentDTO.setUnliked(unliked(member, comment));
            commentDTOList.add(commentDTO);
        }
        return commentDTOList;
    }

    public CommentDTO findById(Long id) {
        Comment comment = commentRepository.findById(id).get();
        CommentDTO commentDTO = CommentDTO.toCommentDTO(comment);
        return commentDTO;
    }

    public void delete(Long id) {
        Comment comment = commentRepository.findById(id).get();
        commentRepository.delete(comment);
    }

    @Transactional
    public void like(CommentDTO commentDTO, String username) {
        Comment comment = commentRepository.findById(commentDTO.getId()).get();
        Member member = memberRepository.findByUsername(username).get();
        if(comment.getMember().getUsername().equals(username)){ // 자신이 작성한 댓글
            return;
        }
        if(likeRepository.existsByMemberAndComment(member, comment)){ // 이미 좋아요 누른 댓글
            likeRepository.deleteByMemberAndComment(member, comment);
            return;
        }
        if(unlikeRepository.existsByMemberAndComment(member, comment)){
            return;
        }
        Like like = new Like();
        like.setComment(comment);
        like.setMember(member);
        likeRepository.save(like);
    }

    public Long likeCount(Long id) {
        return likeRepository.countByCommentId(id);
    }

    private boolean liked(Member member, Comment comment) {
        return likeRepository.existsByMemberAndComment(member, comment);
    }

    @Transactional
    public void unlike(CommentDTO commentDTO, String username) {
        Comment comment = commentRepository.findById(commentDTO.getId()).get();
        Member member = memberRepository.findByUsername(username).get();
        if(comment.getMember().getUsername().equals(username)){
            return;
        }

        if(unlikeRepository.existsByMemberAndComment(member, comment)){
            unlikeRepository.deleteByMemberAndComment(member, comment);
            return;
        }
        if(likeRepository.existsByMemberAndComment(member, comment)){
            return;
        }
        Unlike unlike = new Unlike();
        unlike.setComment(comment);
        unlike.setMember(member);
        unlikeRepository.save(unlike);
    }

    private Long unlikeCount(Long id) {
        return unlikeRepository.countByCommentId(id);
    }

    private boolean unliked(Member member, Comment comment) {
        return unlikeRepository.existsByMemberAndComment(member, comment);
    }

}
