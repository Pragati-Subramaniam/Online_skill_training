package com.example.onlineskill.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.onlineskill.model.Membership;

@Repository
public interface MembershipRepository extends JpaRepository<Membership,Long> {

}
