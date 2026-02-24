package Q2;

public class UserService {
    private INotification notification;

    public UserService(INotification notification) {
        this.notification = notification;
    }

    public void registerUser(String username) {
        System.out.println("Registering user: " + username);
        notification.sendNotification("Welcome " + username);
    }
}
