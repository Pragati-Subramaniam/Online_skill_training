package com.example.onlineskill.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.onlineskill.model.Member;
import com.example.onlineskill.repository.MemberRepository;


@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    public MemberRepository repository;

    @Override
    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    @Override
    public List<Member> getMembers(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    @Override
    public Member saveMember(Member member) {
        return repository.save(member);
    }
     
    @Override
    public Member getMemberById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Member createMember(Member member) {
        return repository.save(member);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        member.setMemberId(id);
        return repository.save(member);
    }
}


    