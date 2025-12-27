package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepo repository;

    public MemberServiceImpl(MemberRepo repository) {
        this.repository = repository;
    }

    @Override
    public Member addMember(Member member) {
        return repository.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member existing = repository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        existing.setEmail(member.getEmail());
        return repository.save(existing);
    }

    @Override
    public boolean deleteMember(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    @Override
    public List<Member> getMembersByPhone(String phone) {
        return repository.findByPhone(phone);
    }

    @Override
    public List<Member> getMembersByEmail(String email) {
        return repository.findByEmail(email);
    }
}
