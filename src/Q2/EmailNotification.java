package Q2;

public class EmailNotification implements INotification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending email: " + message);
    }

}
