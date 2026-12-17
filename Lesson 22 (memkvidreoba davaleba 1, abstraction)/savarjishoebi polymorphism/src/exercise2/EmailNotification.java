package exercise2;

public class EmailNotification extends Notification {
    private String email;

    public EmailNotification(String message, String email) {
        super(message);
        this.email = email;
    }

    @Override
    public void send() {
        super.send();
        System.out.println("ელფოსტაზე: " + email);
    }
}
