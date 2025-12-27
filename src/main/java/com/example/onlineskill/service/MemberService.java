package com.example.onlineskill.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.onlineskill.model.Member;

@Service
public interface MemberService {
    public List<Member> getAllMembers();
    public List<Member> getMembers(int page, int size);
    public Member createMember( Member member);
    public Member saveMember(Member member);
    public Member getMemberById(Long id);
    public Member updateMember( Long id,  Member member);

}