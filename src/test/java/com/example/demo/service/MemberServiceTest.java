package com.example.demo.service;

import com.example.demo.domain.Member;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.MemoryMemberRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {

    MemberService memberService;
    MemoryMemberRepository memoryMemberRepository;

    @BeforeEach // 함수 실행 전>?
    public void beforeEach() { //이렇게 하면 객체를 생성하여도 공유가 가능하다.
        memoryMemberRepository = new MemoryMemberRepository();
        memberService = new MemberService(memoryMemberRepository);
    }

    @AfterEach //함수 실행 후
    public void clear() {
        memoryMemberRepository.clearStore();
    }
    @Test
    void join() {
        //given 이 데이터 기반이구나.
        Member member = new Member();
        member.setName("hello");
        //when 이걸 검증하는 구나.
        Long saveId = memberService.join(member);
        //then 결과가 이렇게 나옴.
        Member findMember = memberService.findOne(saveId).get();
        assertEquals(member.getName(), findMember.getName());

    }

    @Test
    void findMembers() {
        Member member1 = new Member();
        member1.setName("Spring");

        Member member2 = new Member();
        member2.setName("Spring");

        memberService.join(member1);
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> memberService.join(member2));//동일
        assertEquals(e.getMessage(), "이미 존재하는 회원입니다.");
    }

    @Test
    void findMemberById() {
    }
}