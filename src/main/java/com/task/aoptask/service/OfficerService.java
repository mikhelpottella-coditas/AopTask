package com.task.aoptask.service;

import com.task.aoptask.dao.LogDao;
import com.task.aoptask.dao.OfficerDao;
import com.task.aoptask.entity.Log;
import com.task.aoptask.entity.Officer;
import com.task.aoptask.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficerService {

    private final OfficerDao officerDao;
    private final PasswordEncoder passwordEncoder;
    private final LogDao logDao;

    public Officer registerOfficer(Officer officer) {
        officer.getUser().setRole(Role.OFFICER);
        officer.getUser().setPassword(passwordEncoder.encode(officer.getUser().getPassword()));
        return officerDao.save(officer);
    }

    public List<Log> getLogs() {
        return logDao.findAll();
    }
}
