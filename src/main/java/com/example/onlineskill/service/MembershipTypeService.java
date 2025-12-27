package com.example.onlineskill.service;

import java.util.List;

import com.example.onlineskill.model.MembershipType;

public interface MembershipTypeService {
    MembershipType saveMembershipType(MembershipType membershipType);
    List<MembershipType> getAllMembershipTypes();
    MembershipType getMembershipTypeById(Long id);
    List<MembershipType> getMembershipTypesByName(String name);
    List<MembershipType> getMembershipTypesByPriceRange(double min, double max);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(int months);
    List<MembershipType> getMembershipTypesByPriceLessThan(double price);
}
