package Q2;

public class SMSNotification implements INotification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending SMS: " + message);
    }

}
