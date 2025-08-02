package org.example.controller;

import org.example.entity.RestBean;
import org.example.entity.RestBean2;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserControoller {
    @GetMapping("/name")
    public RestBean2<String> name(){
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return RestBean2.success(user.getUsername());
    }
}
