package com.task.aoptask.service;

import com.task.aoptask.Role;
import com.task.aoptask.dao.AdminRepo;
import com.task.aoptask.entity.Admin;
import com.task.aoptask.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepo adminRepo;


    public Admin registerAdmin(Admin admin) {
        admin.getUser().setRole(Role.ADMIN);
        return adminRepo.save(admin);
    }
}
