package exercise2;

public class Main {
    public static void main(String[] args) {
        Notification[] notifications = {
                new Notification("hello"),
                new EmailNotification("bye", "asdf@asd.com"),
                new SmsNotification("nice", "555555555")
        };

        for(Notification notification : notifications) {
            notification.send();
            System.out.println();
        }
    }
}
