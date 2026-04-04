package com.task.aoptask.dao;

import com.task.aoptask.entity.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AdministratorDao extends JpaRepository<Administrator, Long> {
}
