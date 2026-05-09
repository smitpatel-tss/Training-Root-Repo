package com.tss.DynamicDI.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;

@RequiredArgsConstructor
public class NotificationProcessor {
    private HashMap<String, NotificationService> notificationProcessor;
    private final NotificationService defaultService;

    public void send(String type, String message, String recipient){
        NotificationService notificationService=notificationProcessor.get("type");
         if(notificationService==null){
             defaultService.sendNotification(message,recipient);
         }
         notificationService.sendNotification(message,recipient);
    }

}
