package Q6_ISP;

public class main {
    public static void main(String[] args) {
        guest guestUser = new guest();
        memberUser member = new memberUser();
        superAdmin adminUser = new superAdmin();

        System.out.println("Guest User:");
        guestUser.viewDocument();

        System.out.println("\nMember User:");
        member.viewDocument();
        member.addComment();

        System.out.println("\nAdmin User:");
        adminUser.viewDocument();
        adminUser.addComment();
        adminUser.deleteUser();
        adminUser.modifySystem();
    }
}
