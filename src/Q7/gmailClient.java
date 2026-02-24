package Q7;

public class gmailClient implements emailSender {
    @Override
    public void sendEmail(String email, String message) {
        System.out.println("Sending email to " + email + " with message: " + message);
    }

}
