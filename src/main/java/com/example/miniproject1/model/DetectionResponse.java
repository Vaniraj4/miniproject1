package com.example.miniproject1.model;

public class DetectionResponse {

    private String objectName;
    private String message;

    public DetectionResponse() {}

    public DetectionResponse(String objectName, String message) {
        this.objectName = objectName;
        this.message = message;
    }

    public String getObjectName() { return objectName; }
    public String getMessage() { return message; }

    public void setObjectName(String objectName) {
        this.objectName = objectName;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}