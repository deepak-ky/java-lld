package org.example.factory.notifcation_channels;

import org.example.factory.Notification;

public class WhatsAppNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending a whatsapp message : " + message);
    }
}
