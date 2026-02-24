package Q2;

public class main {
    public static void main(String[] args) {
        INotification emailNotification = new EmailNotification();
        UserService userServiceEmail = new UserService(emailNotification);
        userServiceEmail.registerUser("Sai");

        INotification smsNotification = new SMSNotification();
        UserService userServiceSMS = new UserService(smsNotification);
        userServiceSMS.registerUser("Peter");
    }
}
