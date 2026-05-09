package com.tss.DynamicDI.service;

import org.springframework.stereotype.Service;

@Service("whatsapp")
public class WhatsappNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("WHATSAPP for : "+recipient+"\nMessage: "+message);
    }
}
