package org.example.factory.notifcation_channels;

import org.example.factory.Notification;

public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending an Email Notification with message : \"" + message + "\"");
    }
}
