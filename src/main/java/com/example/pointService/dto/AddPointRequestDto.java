package com.example.pointService.dto;

import lombok.Getter;

@Getter
public class AddPointRequestDto {
    private Long userId;
    private int amount;
}
