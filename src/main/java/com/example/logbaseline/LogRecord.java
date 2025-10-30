package com.example.logbaseline;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// [타임스탬프, {로그 객체}] 형태의 배열을 받기 위한 DTO
public class LogRecord {

    private final double timestamp;
    private final LogContent record;

    @JsonCreator
    public LogRecord(double timestamp, LogContent record) {
        this.timestamp = timestamp;
        this.record = record;
    }

    public double getTimestamp() {
        return timestamp;
    }

    public LogContent getRecord() {
        return record;
    }

    // { "log": "..." } 형태의 객체를 받기 위한 내부 클래스
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class LogContent {
        private String log;

        public String getLog() {
            return log;
        }

        public void setLog(String log) {
            this.log = log;
        }
    }
}
