package com.task.aoptask.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Logging {

    @Id @GeneratedValue
    private Long id;

    private List<String> logs;

    public void addLogs(String l){
        if(logs==null) logs = new ArrayList<>();
        logs.add(l);
    }

}
