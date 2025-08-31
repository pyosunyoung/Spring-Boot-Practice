package com.example.demo.repository;

import com.example.demo.domain.Member;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;


class MemoryMemberRepositoryTest {

    MemoryMemberRepository repository = new MemoryMemberRepository();



    @AfterEach //각 테스트 함수 동작이 종료되어지면 실행하는 함수
    public void afterEach() {
        repository.clearStore(); //데이터 클리어
    }

    @Test
    public void save(){
        Member member = new Member();
        member.setName("Spring");

        repository.save(member);

        Member result =  repository.findById(member.getId()).get(); // optinal에서 값을 꺼낼땐 .get을 붙여줘야힘.
        Assertions.assertEquals(member.getName(), result.getName());
//        assertThat(member).isEqulTo(result);
    }

    @Test
    public void findByName(){
        Member member1 = new Member();
        member1.setName("Spring1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("Spring2");
        repository.save(member2);

        Member result = repository.findByName("Spring1").get();
        Assertions.assertEquals(member1.getName(), result.getName());
    }

    @Test
    public void findAll(){
        Member member1 = new Member();
        member1.setName("Spring1");
        repository.save(member1);

        Member membe2 = new Member();
        membe2.setName("Spring2");
        repository.save(membe2);

        List<Member> result = repository.findAll();
        Assertions.assertEquals(2, result.size());
//        assertThat(result.size()).isEqualTo(2);
    }

}
