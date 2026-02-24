package Q6_ISP;

public class superAdmin implements readable, commentable, adminWritable {
    @Override
    public void viewDocument() {
        System.out.println("Viewing...");
    }

    @Override
    public void addComment() {
        System.out.println("Commenting...");
    }

    @Override
    public void deleteUser() {
        System.out.println("User deleted from database");
    }

    @Override
    public void modifySystem() {
        System.out.println("System modified");
    }

}
