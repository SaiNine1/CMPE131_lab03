package Q1_srp;

public class main {
    public static void main(String[] args) {
        UserRepo userRepo = new UserRepo();
        EmailService emailService = new EmailService();
        UserService userService = new UserService(userRepo, emailService);

        userService.registerUser("Sai", "Sai@gmail.com");
    }
}