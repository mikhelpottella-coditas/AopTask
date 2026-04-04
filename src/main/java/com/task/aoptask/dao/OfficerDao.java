package com.task.aoptask.dao;

import com.task.aoptask.entity.Officer;
import org.hibernate.query.criteria.JpaFetchParent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficerDao extends JpaRepository<Officer,Long> {
}
