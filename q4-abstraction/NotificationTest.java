/*
 Name: Mawulawoe Kodjo Kulekpo
 Student ID: 22486702
 Question: 4 - Abstraction
*/

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0551234567",
                "This is a very long notification message designed "
                + "to test the SMS charging system. It contains more "
                + "than one hundred and sixty characters to ensure "
                + "that the correct additional charge is applied."
        ));

        // Invalid SMS recipient
        service.add(new SmsNotification(
                "241234567",
                "Your registration is incomplete."
        ));

        // Valid email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your assignment has been received."
        ));

        // Invalid email recipient
        service.add(new EmailNotification(
                "studentgmail.com",
                "Please provide a valid email address."
        ));

        // Valid push notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new announcement."
        ));

        // Send all notifications
        System.out.println("NOTIFICATION RESULTS");
        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        // Schedule supported notifications
        System.out.println("\nSCHEDULED NOTIFICATIONS");
        service.scheduleAll("2026-12-28 09:00");
    }
}