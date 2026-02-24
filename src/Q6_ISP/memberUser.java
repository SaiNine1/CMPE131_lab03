package Q6_ISP;

public class memberUser implements readable, commentable {
    @Override
    public void viewDocument() {
        System.out.println("I am reading");
    }

    @Override
    public void addComment() {
        System.out.println("I am leaving a review");
    }  

}
