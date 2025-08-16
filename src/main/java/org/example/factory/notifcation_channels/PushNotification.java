package org.example.factory.notifcation_channels;

import org.example.factory.Notification;

public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Send a PN : " + message);
    }
}
