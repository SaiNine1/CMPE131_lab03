package Q1_srp;

public class UserRepo {
    private String dbUrl = "jdbc:mysql://localhost:3306/mydb";
    private String dbUser = "admin";

    public void saveUser(String username, String email) {
        System.out.println("Connecting to Database at " + dbUrl);
        System.out.println("Saving user: " + username + ", " + email);
        System.out.println("User saved successfully.");
    }
}
