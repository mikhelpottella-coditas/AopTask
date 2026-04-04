package com.task.aoptask.controller;

import com.task.aoptask.annotations.OfficerOnly;
import com.task.aoptask.dto.LogResponseAdministratorDto;
import com.task.aoptask.entity.Log;
import com.task.aoptask.service.OfficerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.annotation.Retention;
import java.util.List;

@RestController
@RequiredArgsConstructor
@OfficerOnly
@RequestMapping("/officer")
public class OfficerController {

    private final OfficerService officerService;

    @GetMapping("/log")
    public List<Log> getLogs(){
        return officerService.getLogs();
    }

}
