package com.example.demo.repository;

import com.example.demo.domain.Member;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class JpaMemberRepository implements MemberRepository {

    private final EntityManager em; //jpa는 entitiyManger로 모든것이 동작됨.(db와 통신하는 것을 하려면 이것을 해야함 무조건)

    public JpaMemberRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public Member save(Member member) {
        em.persist(member); //이렇게 하면 끝? 개꿀 //persist 영구적으로 저장한다는 뜻?
        return member;
    }

    @Override
    public Optional<Member> findById(Long id) {
        Member member = em.find(Member.class, id);
        return Optional.ofNullable(member);
    }

    @Override
    public Optional<Member> findByName(String name) {
        List<Member> result = em.createQuery("select m from Member m where m.name = :name", Member.class)
                .setParameter("name", name)
                .getResultList();
        return result.stream().findAny(); // OPTIONAL로 반환하기 위해서 이렇게 STREAM 한듯?
    }

    @Override
    public List<Member> findAll() {
        return em.createQuery("select m from Member m", Member.class) //
                .getResultList();
        //보통 테이블로 검색하는데 여기선 객체(entitiy) 자체를 검색해버림, as m 생략되어있음
        //매핑이 되어있어서 저거 한줄만 하면 됨.
    }
}
