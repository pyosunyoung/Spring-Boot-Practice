package com.example.demo.repository;


import com.example.demo.domain.Member;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    Member save(Member member); // 회원 저장
    Optional<Member> findById(Long id); //회원 찾기
    Optional<Member> findByName(String name);
    List<Member> findAll(); //전체 회원을 반환

    //optional => null을 반환하는 것을 방지하는 것?
}
