package com.task.aoptask.controller;

import com.task.aoptask.dao.LoggingRepo;
import com.task.aoptask.entity.Logging;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/administrator")
public class AdministratorController {

    LoggingRepo repo;

    @GetMapping("/logs")
    public List<Logging> printLogs(){
        return repo.findAll();
    }

}
