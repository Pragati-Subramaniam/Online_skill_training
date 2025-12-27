package com.example.onlineskill.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.onlineskill.model.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {

}
