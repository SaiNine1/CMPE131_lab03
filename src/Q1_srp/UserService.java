package Q1_srp;

public class UserService {
    private UserRepo userRepo;
    private EmailService emailService;

    public UserService(UserRepo userRepo, EmailService emailService) {
        this.userRepo = userRepo;
        this.emailService = emailService;
    }

    public void registerUser(String username, String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid Email");
        }

        userRepo.saveUser(username, email);
        emailService.sendWelcomeEmail(email, username);

        System.out.println("User registered successfully!");
    }
}
