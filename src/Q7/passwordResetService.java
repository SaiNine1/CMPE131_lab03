package Q7;

public class passwordResetService {
    private emailSender emailSender;

    public passwordResetService(emailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void resetPassword(String email) {
        String message = "Your password has been reset. Your new password is . . .";
        emailSender.sendEmail(email, message);
    }
}
