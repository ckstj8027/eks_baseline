package com.example.logbaseline;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LogRecord {

    private String log;
    private String message;

    public String getLog() {
        if (this.log != null && !this.log.isEmpty()) {
            return this.log;
        } else {
            return this.message;
        }
    }

    public void setLog(String log) {
        this.log = log;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
