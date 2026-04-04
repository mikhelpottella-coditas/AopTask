package com.task.aoptask.service;

import com.task.aoptask.dao.AdministratorDao;
import com.task.aoptask.dao.LogDao;
import com.task.aoptask.dto.LogResponseAdministratorDto;
import com.task.aoptask.entity.Administrator;
import com.task.aoptask.entity.Log;
import com.task.aoptask.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdministratorService {


    private final PasswordEncoder passwordEncoder;
    private final AdministratorDao administratorDao;
    private final LogDao logDao;

    public Administrator registerAdministrator(Administrator administrator) {
        administrator.getUser().setRole(Role.ADMINISTRATOR);
        administrator.getUser().setPassword(passwordEncoder.encode(administrator.getUser().getPassword()));
        return administratorDao.save(administrator);
    }

    public List<LogResponseAdministratorDto> getLogs() {
        List<Log> logList = logDao.findAll();
        List<LogResponseAdministratorDto> logResponseAdministratorDtoList = new ArrayList<>();
        logList.forEach(log -> {
            logResponseAdministratorDtoList.add(new LogResponseAdministratorDto(log.getAction(),log.getTimeOfExecution(),log.getTime()));
        });
        return logResponseAdministratorDtoList;
    }
}
