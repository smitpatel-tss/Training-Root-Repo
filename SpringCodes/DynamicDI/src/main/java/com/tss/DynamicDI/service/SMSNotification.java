package com.tss.DynamicDI.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("sms")
@Primary
public class SMSNotification implements NotificationService{
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("SMS for : "+recipient+"\nMessage: "+message);
    }
}
