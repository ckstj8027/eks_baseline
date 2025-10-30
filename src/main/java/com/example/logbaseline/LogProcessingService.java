package com.example.logbaseline;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class LogProcessingService {

    private final Queue<LogRecord.LogContent> logQueue = new ConcurrentLinkedQueue<>();
    private final BaselineMetrics baselineMetrics = new BaselineMetrics();
    private final MetricHistoryRepository metricHistoryRepository;

    public LogProcessingService(MetricHistoryRepository metricHistoryRepository) {
        this.metricHistoryRepository = metricHistoryRepository;
    }

    @PostConstruct
    public void init() {
        Optional<MetricHistory> latestHistory = metricHistoryRepository.findTopByOrderByTimestampDesc();
        latestHistory.ifPresent(history -> {
            baselineMetrics.setLogVolume(history.getLogVolume());
            baselineMetrics.setErrorRate(history.getErrorRate());
            System.out.println("Baseline initialized from DB: " + baselineMetrics);
        });
    }

    public void processLogs(List<LogRecord> logRecords) {
        for (LogRecord logRecord : logRecords) {
            if (logRecord != null && logRecord.getRecord() != null) {
                logQueue.add(logRecord.getRecord());
            }
        }
    }

    @Scheduled(fixedRate = 60000)
    public void analyzeLogs() {
        long currentLogVolume = logQueue.size();
        long currentErrorCount = logQueue.stream()
                .filter(log -> log.getLog() != null && log.getLog().contains("ERROR"))
                .count();

        double currentErrorRate = (currentLogVolume == 0) ? 0.0 : (double) currentErrorCount / currentLogVolume;
        MetricHistory newHistory = new MetricHistory(LocalDateTime.now(), currentLogVolume, currentErrorRate);
        metricHistoryRepository.save(newHistory);

        if (baselineMetrics.getLogVolume() == 0 && baselineMetrics.getErrorRate() == 0.0) {
            baselineMetrics.setLogVolume(currentLogVolume);
            baselineMetrics.setErrorRate(currentErrorRate);
            System.out.println("Initial baseline established: " + baselineMetrics);
        } else {
            double logVolumeChange = (baselineMetrics.getLogVolume() == 0) ? 0.0 : (double) (currentLogVolume - baselineMetrics.getLogVolume()) / baselineMetrics.getLogVolume();
            double errorRateChange = currentErrorRate - baselineMetrics.getErrorRate();

            if (Math.abs(logVolumeChange) > 0.5) {
                System.out.println("ALERT: Log volume changed significantly: " + String.format("%.2f", logVolumeChange * 100) + "%");
            }

            if (errorRateChange > 0.5) {
                System.out.println("ALERT: Error rate increased significantly: " + String.format("%.2f", errorRateChange * 100) + "%");
            }

            baselineMetrics.setLogVolume((baselineMetrics.getLogVolume() + currentLogVolume) / 2);
            baselineMetrics.setErrorRate((baselineMetrics.getErrorRate() + currentErrorRate) / 2);
        }

        logQueue.clear();
    }
}
