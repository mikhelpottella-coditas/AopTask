package com.task.aoptask.controller;

import com.task.aoptask.annotations.AdministratorOnly;
import com.task.aoptask.dto.LogResponseAdministratorDto;
import com.task.aoptask.entity.Log;
import com.task.aoptask.service.AdministratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/administrator")
@AdministratorOnly
public class AdministratorController {

    private final AdministratorService administratorService;

    @GetMapping("/log")
    public List<LogResponseAdministratorDto> getLogs(){
        return administratorService.getLogs();
    }

}
