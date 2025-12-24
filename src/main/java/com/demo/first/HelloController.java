package com.demo.first;

import com.demo.first.app.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {


    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World";
    }

    @GetMapping("/user")
    //@RequestMapping(value = "/user",method = RequestMethod.GET) can be at class level for avoiding the code duplicatiobn
    public User getUser() {
        return new User(1, "Reyansh", "abc");
    }


}
