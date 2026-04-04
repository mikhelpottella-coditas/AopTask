package com.task.aoptask.dto;

import lombok.Data;
import lombok.Getter;

import java.util.List;

@Data
public class OrderRequestDto {

    private List<Long> productIdList;

}
