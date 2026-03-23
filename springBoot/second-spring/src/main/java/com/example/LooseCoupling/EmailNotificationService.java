package com.example.LooseCoupling;

import org.springframework.stereotype.Component;

@Component
public class EmailNotificationService implements NotificationService{
    @Override
    public void send(String message) {
        // Code to send an email notification
        System.out.println("Email notification sent: " + message);
    }
}
