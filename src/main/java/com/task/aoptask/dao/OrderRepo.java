package com.task.aoptask.dao;

import com.task.aoptask.entity.Orders;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

@Registered
public interface OrderRepo extends JpaRepository<Orders,Long> {
}
