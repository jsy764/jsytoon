package com.example.jsytoon.dto;

import com.example.jsytoon.entity.Member;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberDTO {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String role;

    public static MemberDTO toMemberDTO(Member member) {
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setId(member.getId());
        memberDTO.setUsername(member.getUsername());
        memberDTO.setPassword(member.getPassword());
        memberDTO.setEmail(member.getEmail());
        memberDTO.setRole(member.getRole());
        return memberDTO;
    }
}
