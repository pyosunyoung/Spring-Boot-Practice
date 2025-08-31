package com.example.demo.controller;

public class MemberForm {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) { // 폼에서 입력한 값을 private이니 바로 못넘겨주기 떄문에 자동으로 setNmae을 호출해서 값을 삽입함.
        this.name = name;
    }
}
