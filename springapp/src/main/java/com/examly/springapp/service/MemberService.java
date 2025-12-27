package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Member;

public interface MemberService {
    Member addMember(Member member);
    List<Member> getAllMembers();
    Member getMemberById(Long id);
    Member updateMember(Long id, Member member);
    boolean deleteMember(Long id);
    List<Member> getMembersByPhone(String phone);
    List<Member> getMembersByEmail(String email);
}
