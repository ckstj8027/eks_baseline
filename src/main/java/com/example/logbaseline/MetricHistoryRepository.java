package com.example.logbaseline;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface MetricHistoryRepository extends JpaRepository<MetricHistory, Long> {
    List<MetricHistory> findByTimestampAfter(LocalDateTime timestamp);
    Optional<MetricHistory> findTopByOrderByTimestampDesc(); // 가장 최근 데이터 1건 조회
}
