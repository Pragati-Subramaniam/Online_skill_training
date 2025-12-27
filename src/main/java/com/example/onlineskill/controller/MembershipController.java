package com.example.onlineskill.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/membership")
public class MembershipController {
    @GetMapping("/{id}")
    public String getMembership(@PathVariable Long id){
        return "Membership"+id;
    }

}
