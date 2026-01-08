package com.example.camera.service;

import com.example.camera.model.CameraData;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class FrameBroadcaster {
    private final SimpMessagingTemplate messagingTemplate;
    private String currentImageBase64 = ""; // Храним последнее изображение

    public FrameBroadcaster(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void broadcastFrame(CameraData data) {
        messagingTemplate.convertAndSend("/app/camera-data", data);
    }

    public void broadcastVideo(String imageBase64) {
        if (imageBase64 == null || imageBase64.isEmpty()) {
            System.err.println("Ошибка: imageBase64 пуст!");
            return;
        }
        currentImageBase64 = imageBase64; // Сохраняем последнее изображение
        messagingTemplate.convertAndSend("/app/camera-video", imageBase64);
    }

    // Метод для получения текущего изображения
    public String getCurrentImage() {
        return currentImageBase64;
    }
}


