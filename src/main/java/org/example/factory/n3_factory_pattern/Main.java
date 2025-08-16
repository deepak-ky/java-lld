package org.example.factory.n3_factory_pattern;

public class Main {
    public static void main(String[] args) {
        NotificationCreator creator;

        creator = new EmailNotificationCreator();
        creator.send("Hey, thank you for signing up");

        creator = new SMSNotificationCreator();
        creator.send("Your OTP for txn is 123456");

        creator = new PushNotificationCreator();
        creator.send("check out our new collection");
    }
}
