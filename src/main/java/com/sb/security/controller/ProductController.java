package com.sb.security.controller;

import com.sb.security.entity.UserInfo;
import com.sb.security.repo.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @Autowired
    private UserInfoRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/welcome")
    public String welcomeMessage() {
        return "Welcome to spring Security";
    }

    @GetMapping("/welcome2")
    public String welcometwo() {
        return "Welcome2 to spring Security";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String admin() {
        return "Admin to spring Security";
    }

    @GetMapping("/id")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public String id() {
        return "id to spring Security";
    }

    @PostMapping("/new")
    public String addNewuser(@RequestBody UserInfo userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        repository.save(userInfo);
        return "Successfully Saved";
    }


}
