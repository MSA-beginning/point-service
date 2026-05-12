package com.example.pointService.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PointRepository extends JpaRepository<Point, Long> {
    // 나중에 Service 로직 짤 때 사용
    Optional<Point> findByUserId(Long userId);
}