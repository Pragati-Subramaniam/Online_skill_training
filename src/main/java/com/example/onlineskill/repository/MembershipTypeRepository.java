package com.example.onlineskill.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.onlineskill.model.MembershipType;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType,Long>{
    List<MembershipType> findByPriceBetween(double min, double max);
    List<MembershipType> findByDurationInMonthsGreaterThan(int months);
    List<MembershipType> findByTypeName(String typeName);
    List<MembershipType> findByPriceLessThan(double price);
}