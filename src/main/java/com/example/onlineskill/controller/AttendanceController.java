package com.example.onlineskill.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
@RequestMapping("/attendance")
public class AttendanceController {
    @GetMapping("/{id}")
    public String getAttendance(@PathVariable Long id){
        return "Attendance" + id;
    }


}
