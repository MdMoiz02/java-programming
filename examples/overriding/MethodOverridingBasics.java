class Notification {
    void send(String recipient) {
        System.out.println("Sending a notification to " + recipient);
    }
}

class EmailNotification extends Notification {
    @Override
    void send(String recipient) {
        System.out.println("Sending an email to " + recipient);
    }
}

class SmsNotification extends Notification {
    @Override
    void send(String recipient) {
        System.out.println("Sending an SMS to " + recipient);
    }
}

public class MethodOverridingBasics {
    public static void main(String[] args) {
        Notification[] notifications = {
            new Notification(),
            new EmailNotification(),
            new SmsNotification()
        };

        for (Notification notification : notifications) {
            notification.send("Alex");
        }
    }
}
