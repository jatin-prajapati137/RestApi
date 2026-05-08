package com.demo.RestApi.UserOne;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ControllerUserOne {

    @GetMapping("/hi")
    public String sayHii(){
        return "Hii Everyone";
    }

    @GetMapping("/get")
    public UserDemo getUser(){
        return new UserDemo(1,"jatin", "jatin@gmail.com", "indore");
    }
}
