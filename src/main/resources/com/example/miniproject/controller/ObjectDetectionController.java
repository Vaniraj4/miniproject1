package com.example.miniproject.controller;

import com.example.miniproject.model.DetectionResponse;
import com.example.miniproject.service.ObjectDetectionService;
import com.example.miniproject.util.VoiceUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/detect")   // IMPORTANT
public class ObjectDetectionController {

    @Autowired
    private ObjectDetectionService service;

    @PostMapping   // IMPORTANT
    public DetectionResponse detectObject(@RequestParam("file") MultipartFile file) {

        String result = service.detectObject(file);
        String voice = VoiceUtil.generateVoiceMessage(result);

        return new DetectionResponse(result, voice);
    }
}