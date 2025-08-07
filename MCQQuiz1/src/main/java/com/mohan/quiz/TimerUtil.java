package com.mohan.quiz;

public class TimerUtil {
    private long startTime;
    private int durationMinutes;

    public TimerUtil(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void start() {
        this.startTime = System.currentTimeMillis();
    }

    public boolean isTimeUp() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000; // seconds
        return elapsed >= durationMinutes * 60;
    }
}
