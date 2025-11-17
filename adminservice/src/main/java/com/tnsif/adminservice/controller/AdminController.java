package com.tnsif.adminservice.controller;



import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")  // ✅ this is your correct base path
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping
    public Admin createAdmin(@RequestBody Admin admin) {
        return adminRepository.save(admin);
    }

    @GetMapping
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
}