package com.example.onlineskill.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.onlineskill.model.MembershipType;
import com.example.onlineskill.service.MembershipTypeService;

@RestController
@RequestMapping("/api/membership-types")
@CrossOrigin(origins = "*")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService service;

    @PostMapping({"", "/"})
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType savedType = service.saveMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedType);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        MembershipType updatedType = service.saveMembershipType(membershipType);
        return ResponseEntity.ok(updatedType);
    }

    @GetMapping({"", "/"})
    public List<MembershipType> getAllMembershipTypes() {
        return service.getAllMembershipTypes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        MembershipType type = service.getMembershipTypeById(id);
        if (type == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(type);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> types = service.getMembershipTypesByName(name);
        if (types.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(types);
    }

    @GetMapping("/price")
    public List<MembershipType> getMembershipTypesByPriceRange(@RequestParam double min, @RequestParam double max) {
        return service.getMembershipTypesByPriceRange(min, max);
    }

    @GetMapping("/duration-greater/{months}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable int months) {
        List<MembershipType> types = service.getMembershipTypesByDurationGreaterThan(months);
        if (types.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(types);
    }

    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable double price) {
        List<MembershipType> types = service.getMembershipTypesByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }
        return ResponseEntity.ok(types);
    }
}