package com.example.miniproject1.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ObjectDetectionService {

    public String detectObject(MultipartFile file) {

        String fileName = file.getOriginalFilename();

        if (fileName != null && fileName.contains("person")) {
            return "Person detected in front of you";
        } else if (fileName != null && fileName.contains("chair")) {
            return "Chair detected nearby";
        } else {
            return "Unknown object detected";
        }
    }
}