package Q7;

public class main {
    public static void main(String[] args) {
        emailSender gmail = new gmailClient();
        passwordResetService passwordResetService = new passwordResetService(gmail);
        passwordResetService.resetPassword("sai@gmail.com");
    }
}