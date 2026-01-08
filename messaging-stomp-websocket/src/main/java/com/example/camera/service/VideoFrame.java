package com.example.camera.service;

public class VideoFrame {
    private String imageBase64;

    public String getImageBase64() {
        return imageBase64;
    }

    // Добавляем логирование в сеттер
    public void setImageBase64(String imageBase64) {
        System.out.println("[DEBUG] SETTER вызван! Значение: "
                + (imageBase64 != null ? imageBase64.length() + " символов" : "null"));
        this.imageBase64 = imageBase64;
    }
}
