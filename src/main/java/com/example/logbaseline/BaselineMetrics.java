package com.example.logbaseline;

public class BaselineMetrics {
    private long logVolume;
    private double errorRate;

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

    @Override
    public String toString() {
        return "BaselineMetrics{" +
                "logVolume=" + logVolume +
                ", errorRate=" + errorRate +
                '}';
    }
}
