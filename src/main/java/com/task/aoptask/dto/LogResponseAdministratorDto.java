package com.task.aoptask.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogResponseAdministratorDto {
    String methodName;
    String duration;
    String timeStamp;


}
