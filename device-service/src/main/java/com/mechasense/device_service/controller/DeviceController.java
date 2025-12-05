package com.mechasense.device_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeviceController {
    @GetMapping("/ping")
    public String ping() {
        return "Device Service is running...";
    }
}
