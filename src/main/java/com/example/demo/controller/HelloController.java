package com.example.demo.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {
    @GetMapping("hello") // 이렇게 하면 웹 어플리케이션에서 /hello라고 하면 이것을 호출하는 것.
    public String hello(Model model) {//mvc
        model.addAttribute("data", "Hello World");//(data:hello world)이런느낌.
        return "hello"; //이 return은 templates에서 hello파일을 찾아서 위 model 데이터를 넘겨줘라
    }

    @GetMapping("hello-mvc")//?name=spring으로 입력햇을 시 name안에 spring이 들어가서 hello-template.html에 넘겨줌
    public String helloMvc(@RequestParam("name") String name, Model model) { // 파라미터를 받음
        model.addAttribute("name", name); // attribute가 키임.m model에 name:spring이 들어감.
        return "hello-template";
    }
    @GetMapping("hello-string")
    @ResponseBody
    public String helloString(@RequestParam("name") String name, Model model) {
        return "Hello " + name; // hello Spring
    } //ResponseBody 때문에 이 문자가 요청한 문자가 그대로 내려감., html태그 그런게 안나오고 문자 그대로만 html파일 만들 필요없이
     //문자 그대로만 출력됨.
    //responseBody가 없으면 파일을 찾아야하는데 있으면 이 문자나, 객체(json)만 반환해서 웹 브라우저에 보내줌.

    //데이터를 내놔라.
    @GetMapping("hello-api")
    @ResponseBody
    public Hello helloApi(@RequestParam("name") String name, Model model) {
        Hello hello = new Hello(); //
        hello.setName(name);
        return hello; //객체를 반환 기본 json으로 반환됨.
    }

    static class Hello { // HelloController.Hello로 접근 가능함.
        private String name; // 컨트롤 + n 밑 방식을 많이 사용함. 프로퍼티 방식.

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

    }
}
