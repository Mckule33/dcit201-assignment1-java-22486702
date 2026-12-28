/*
 Name: Mawulawoe Kodjo Kulekpo
 Student ID: 22486702
 Question: 4 - Abstraction
*/

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification
    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    // Send all notifications and return total valid cost
    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {
            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule only valid notifications that support scheduling
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable schedulable
                    && notification.isValidRecipient()) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}