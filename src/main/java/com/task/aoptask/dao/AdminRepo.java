package com.task.aoptask.dao;

import com.task.aoptask.entity.Admin;
import com.task.aoptask.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends JpaRepository<Admin  ,Long> {
}
