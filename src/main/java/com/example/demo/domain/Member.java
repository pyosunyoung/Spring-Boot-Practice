package com.example.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // ENTITY 이건 JPA가 관리하는 ENTITIY이다.

public class Member {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) // DB가 알아서 ID값을 생성해주는 것 IDNTITY
    private Long id;


    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
