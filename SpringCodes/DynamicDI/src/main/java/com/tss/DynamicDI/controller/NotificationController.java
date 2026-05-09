package com.tss.DynamicDI.controller;

import com.tss.DynamicDI.service.NotificationProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
@RequiredArgsConstructor
public class NotificationController {
    private NotificationProcessor processor;

    @PostMapping("/notify")
    public void sendNotification(
            @RequestParam String message,
            @RequestParam String recipient,
            @RequestParam(required = false) String type
    ){
        processor.send(type,message,recipient);
    }
}
