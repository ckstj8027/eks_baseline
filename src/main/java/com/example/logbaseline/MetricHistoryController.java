package com.example.logbaseline;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/metrics")
public class MetricHistoryController {

    private final MetricHistoryRepository metricHistoryRepository;

    public MetricHistoryController(MetricHistoryRepository metricHistoryRepository) {
        this.metricHistoryRepository = metricHistoryRepository;
    }

    @GetMapping("/history")
    public List<MetricHistory> getMetricHistory() {
        // 최근 1시간 데이터만 조회
        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
        return metricHistoryRepository.findByTimestampAfter(oneHourAgo);
    }
}
