package Q5_ISP;

public class simplePrinter implements printer {
    @Override
    public void printDocument(String document) {
        System.out.println("Printing: " + document);
    }
}
