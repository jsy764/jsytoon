package com.example.jsytoon.service;

import com.example.jsytoon.dto.MemberDTO;
import com.example.jsytoon.entity.Member;
import com.example.jsytoon.repository.MemberRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.zip.DataFormatException;

@Service
@RequiredArgsConstructor
public class MemberService implements UserDetailsService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public void save(MemberDTO memberDTO) {
        Member member = Member.toSaveMember(memberDTO);
        member.setPassword(passwordEncoder.encode(memberDTO.getPassword()));
        memberRepository.save(member);
    }

    public MemberDTO login(MemberDTO memberDTO) {
        Optional<Member> username = memberRepository.findByUsername(memberDTO.getUsername());
        if(username.isPresent()) {
            Member member = username.get();
            if(passwordEncoder.matches(memberDTO.getPassword(), member.getPassword())) {
                MemberDTO dto = MemberDTO.toMemberDTO(member);
                return dto;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public MemberDTO getMember(String username) throws EntityNotFoundException {
        Member member = memberRepository.findByUsername(username).get();
        if(member != null){
            MemberDTO memberDTO = MemberDTO.toMemberDTO(member);
            return memberDTO;
        } else {
            throw new EntityNotFoundException("사용자를 찾을 수 없습니다.");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Member member = memberRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("사용자를 찾을 수 없습니다."));

        return User.builder()
                .username(member.getUsername())
                .password(member.getPassword())
                .authorities(member.getRole().toString())
                .build();
    }
}
