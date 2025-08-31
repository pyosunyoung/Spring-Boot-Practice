package com.example.demo.controller;

import com.example.demo.domain.Member;
import com.example.demo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller //이것을 보고 스프링은 스프링 컨테이너에 이 MemberController객체가 들어감.
public class MemberController {

    private final MemberService memberService;

    @Autowired //생성자에 autowired라고 되어있으면 스프링 컨테이너에서 member service를 가져옴
    //컨트롤러와 서비스와 연결시켜주려면 Autowired 이것이 필요하다.
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/members/new")
    public String createFrom(){
        return "members/createMemberForm"; // html 폼 생성.
    }

    @PostMapping("/members/new") // => 폼 작성 후 여기로 넘어와서
    public String create(MemberForm form){ //이 작성한 name값이 memberForm에 들어오게됨
        Member member = new Member();
        member.setName(form.getName()); // 폼에서 getNmae을 가져온 것을 member setName에 넘겨줌
        memberService.join(member);

        return "redirect:/"; //홈 화면으로 돌아가라.

    }

    @GetMapping("/members")
    public String list(Model model){
        List<Member> members = memberService.findMembers();
        model.addAttribute("members", members);
        return "members/memberList";

    }
}

