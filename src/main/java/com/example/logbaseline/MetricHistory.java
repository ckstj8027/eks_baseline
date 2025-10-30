package com.example.logbaseline;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class MetricHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;
    private long logVolume;
    private double errorRate;

    public MetricHistory() {}

    public MetricHistory(LocalDateTime timestamp, long logVolume, double errorRate) {
        this.timestamp = timestamp;
        this.logVolume = logVolume;
        this.errorRate = errorRate;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public long getLogVolume() {
        return logVolume;
    }

    public void setLogVolume(long logVolume) {
        this.logVolume = logVolume;
    }

    public double getErrorRate() {
        return errorRate;
    }

    public void setErrorRate(double errorRate) {
        this.errorRate = errorRate;
    }
}
