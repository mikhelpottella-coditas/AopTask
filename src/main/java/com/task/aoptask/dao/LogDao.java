package com.task.aoptask.dao;

import com.task.aoptask.entity.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogDao extends JpaRepository<Log,Long> {
}
