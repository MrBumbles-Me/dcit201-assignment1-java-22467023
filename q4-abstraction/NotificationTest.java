// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your payment has been received successfully."));

        service.add(new SmsNotification("0559876543",
                "This is a long SMS message that contains more than one hundred and sixty characters. It is used to test the SMS notification cost calculation in our program. This additional sentence ensures that the message is longer than one hundred and sixty characters."));

        service.add(new EmailNotification("ama@gmail.com",
                "Welcome to our notification service."));

        service.add(new PushNotification("tok_123456789",
                "You have a new notification."));

        service.add(new SmsNotification("12345",
                "Invalid phone number test."));

        System.out.println("SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();

        System.out.println();
        System.out.println("TOTAL COST: GHS " + totalCost);

        System.out.println();
        System.out.println("SCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-28 10:00");
    }
}
