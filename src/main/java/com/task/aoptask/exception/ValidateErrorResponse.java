package com.task.aoptask.exception;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ValidateErrorResponse {

    Integer statusCode;
    Map<String,String> errors;
    LocalDateTime timestamp;

    ValidateErrorResponse(Integer statusCode, Map<String,String> errors , LocalDateTime timestamp) {
        this.statusCode = statusCode;
        this.errors = errors;
        this.timestamp = timestamp;
    }

}