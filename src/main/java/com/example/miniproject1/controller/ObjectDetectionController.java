package com.example.miniproject1.controller;

import com.example.miniproject1.model.DetectionResponse;
import com.example.miniproject1.service.ObjectDetectionService;
import com.example.miniproject1.util.VoiceUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/detect")
public class ObjectDetectionController {

    @Autowired
    private ObjectDetectionService service;

    @PostMapping
    public DetectionResponse detectObject(@RequestParam("file") MultipartFile file) {

        String result = service.detectObject(file);

        String voiceMessage = VoiceUtil.generateVoiceMessage(result);

        return new DetectionResponse(result, voiceMessage);
    }
}