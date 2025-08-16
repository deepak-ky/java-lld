package org.example.factory.notifcation_channels;

import org.example.factory.Notification;

public class SmsNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending a SMS with message : \"" + message + "\"");
    }
}
