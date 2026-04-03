package com.task.aoptask.dao;

import com.task.aoptask.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;


@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    User findByUsername(String username);

}
