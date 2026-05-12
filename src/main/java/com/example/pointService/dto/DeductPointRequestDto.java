package com.example.pointService.dto;

import lombok.Getter;

@Getter
public class DeductPointRequestDto {
    private Long userId;
    private int amount;
}
