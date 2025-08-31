package com.example.demo.repository;

import com.example.demo.domain.Member;

import java.util.*;


public class MemoryMemberRepository implements MemberRepository {

    private static Map<Long, Member> store = new HashMap<>();
    private static long sequence = 0L; //시퀀스 키값 생성한다?


    @Override
    public List<Member> findAll() {
        return new ArrayList<>(store.values()); // member들을 반환해라
    }

    @Override
    public Optional<Member> findByName(String name) {
        return store.values().stream().filter(m -> m.getName().equals(name)).findAny();
    }

    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(store.get(id)); //null값이 나올 수 있다.
    }

    @Override
    public Member save(Member member) {
        member.setId(++sequence);
        store.put(member.getId(), member);
        return member;
    }

    public void clearStore() {
        store.clear(); // 스토어 클리어
    }
}
