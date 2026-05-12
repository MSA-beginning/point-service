package com.example.pointService.service;

import com.example.pointService.domain.Point;
import com.example.pointService.domain.PointRepository;
import com.example.pointService.dto.AddPointRequestDto;
import com.example.pointService.dto.DeductPointRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PointService {
    private final PointRepository pointRepository;

    public void addPoints(AddPointRequestDto addPointRequestDto){
        Point point=pointRepository.findByUserId(addPointRequestDto.getUserId())
                .orElseGet(()->new Point(addPointRequestDto.getUserId(), 0));
        point.addAmount(addPointRequestDto.getAmount());
        pointRepository.save(point);
    }

    public void deductPoints(DeductPointRequestDto deductPointRequestDto){
        Point point=pointRepository.findByUserId(deductPointRequestDto.getUserId())
                .orElseThrow(()->new IllegalArgumentException("사용자의 포인트 정보를 찾을 수 없습니다."));
        point.deductAmount(deductPointRequestDto.getAmount());
        pointRepository.save(point);
    }
}
