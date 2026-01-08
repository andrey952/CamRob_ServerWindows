package com.example.camera.controller;

import com.example.camera.service.FrameBroadcaster;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ImageController {
    private final FrameBroadcaster frameBroadcaster;


    public ImageController(FrameBroadcaster frameBroadcaster) {
        this.frameBroadcaster = frameBroadcaster;
    }

    @GetMapping("/current-image")
    public ResponseEntity<String> getCurrentImage() {
        String imageBase64 = frameBroadcaster.getCurrentImage();
        if (imageBase64.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(imageBase64);
    }
}



