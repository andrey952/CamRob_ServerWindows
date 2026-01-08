package com.example.camera.model;

import java.util.List;

public class CameraData {
    private String frame1;  // base64 JPEG
    private String frame2;  // base64 JPEG
    private Double distance;  // в метрах
    private Long timestamp;    // UNIX-время

    // Геттеры и сеттеры
    public String getFrame1() { return frame1; }
    public void setFrame1(String frame1) { this.frame1 = frame1; }

    public String getFrame2() { return frame2; }
    public void setFrame2(String frame2) { this.frame2 = frame2; }

    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }


    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
}
