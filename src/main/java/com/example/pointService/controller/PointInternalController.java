package com.example.pointService.controller;

import com.example.pointService.dto.AddPointRequestDto;
import com.example.pointService.dto.DeductPointRequestDto;
import com.example.pointService.service.PointService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/points")
@RequiredArgsConstructor
public class PointInternalController {
    private final PointService pointService;

    @PostMapping("/add")
    public ResponseEntity<Void> addPoints(
            @RequestBody AddPointRequestDto addPointRequestDto
    ){
        pointService.addPoints(addPointRequestDto);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/deduct")
    public ResponseEntity<Void> deductPoints(
            @RequestBody DeductPointRequestDto deductPointRequestDto
    ) {
        pointService.deductPoints(deductPointRequestDto);
        return ResponseEntity.noContent().build();
    }
}
