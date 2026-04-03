package com.task.aoptask.service;

import com.task.aoptask.dao.UserRepo;
import com.task.aoptask.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService{

    private final UserRepo userRepo;

    public User saveUser(User user) {
        return userRepo.save(user);
    }



}
