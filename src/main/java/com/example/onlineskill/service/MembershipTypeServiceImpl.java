package com.example.onlineskill.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.onlineskill.model.MembershipType;
import com.example.onlineskill.repository.MembershipTypeRepository;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {
    
    @Autowired
    private MembershipTypeRepository repository;

    @Override
    public MembershipType saveMembershipType (MembershipType membershipType) {
        return repository.save(membershipType);
    }

    @Override
    public List<MembershipType> getAllMembershipTypes() {
        return repository.findAll();
    }

    @Override
    public MembershipType getMembershipTypeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<MembershipType> getMembershipTypesByName(String name) {
        return repository.findByTypeName(name);
    }

    @Override
    public List<MembershipType> getMembershipTypesByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    @Override
    public List<MembershipType> getMembershipTypesByDurationGreaterThan(int months) {
        return repository.findByDurationInMonthsGreaterThan(months);
    }

    @Override
    public List<MembershipType> getMembershipTypesByPriceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }
}