package org.example.factory.n1_without_factory_pattern;

import org.example.factory.NotificationType;

public class Main {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();
        notificationService.sendNotification(NotificationType.EMAIL, "Your request has been processed");
        notificationService.sendNotification(NotificationType.SMS, "OTP to process your requst is 456239");
        notificationService.sendNotification(NotificationType.WHATSAPP, "Track your food order on this ${link}");
        notificationService.sendNotification(NotificationType.PUSH_NOTIFICATION, "Delivery partner has arrived at the restaurant");
    }
}
