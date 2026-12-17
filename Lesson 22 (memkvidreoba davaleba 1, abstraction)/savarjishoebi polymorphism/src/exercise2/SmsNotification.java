package exercise2;

public class SmsNotification extends Notification {
    private String phone;

    public SmsNotification(String message, String phone) {
        super(message);
        this.phone = phone;
    }

    @Override
    public void send() {
        super.send();
        System.out.println("გაიგზავნა ნომერზე: " + phone);
    }
}
