package Q1_srp;

public class EmailService {
    private String smtpServer = "smtp.gmail.com";

    public void sendWelcomeEmail(String email, String username) {
        System.out.println("Connecting to SMTP Server: " + smtpServer);
        System.out.println("Sending welcome email to " + email);
        System.out.println("Welcome " + username + "!");
    }
}
