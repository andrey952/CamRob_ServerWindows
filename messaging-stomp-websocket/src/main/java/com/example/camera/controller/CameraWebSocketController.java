package com.example.camera.controller;

import com.example.camera.model.CameraData;
import com.example.camera.service.FrameBroadcaster;
import com.example.camera.service.VideoFrame;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class CameraWebSocketController {

    private final FrameBroadcaster frameBroadcaster;
    private static final Logger logger = LoggerFactory.getLogger(CameraWebSocketController.class);

    public CameraWebSocketController(FrameBroadcaster frameBroadcaster) {
        this.frameBroadcaster = frameBroadcaster;
    }

    @MessageMapping("/camera/data")
    public void receiveCameraData(CameraData data) {
        logger.info("→→→ ПОЛУЧЕНО CameraData ←←←");
        logger.debug("CameraData: дистанция={} м, время={}", data.getDistance(), data.getTimestamp());

        if (data.getFrame1() == null || data.getFrame1().isEmpty()) {
            logger.warn("WARNING: frame1 пуст! Не отправляем в /app/camera-video");
            // Не вызываем broadcastVideo(), чтобы не слать пустое значение
        } else {
            logger.debug("frame1 (длина): {}", data.getFrame1().length());
            frameBroadcaster.broadcastVideo(data.getFrame1());
        }

        frameBroadcaster.broadcastFrame(data);
    }


    @MessageMapping("/camera/video")
    public void receiveVideoFrame(VideoFrame frame) {
        logger.info("→→→ ПОЛУЧЕНО VideoFrame ←←←");
        if (frame.getImageBase64() == null) {
            logger.error("ERROR: imageBase64 == null!");
            return;
        }
        logger.debug("imageBase64 (длина): {} символов", frame.getImageBase64().length());
        logger.trace("imageBase64 (первые 100 символов): {}", frame.getImageBase64().substring(0, Math.min(100, frame.getImageBase64().length())));

        frameBroadcaster.broadcastVideo(frame.getImageBase64());
    }
}
