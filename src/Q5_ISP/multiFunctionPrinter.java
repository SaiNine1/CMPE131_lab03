package Q5_ISP;

public class multiFunctionPrinter implements printer, scanner, fax {
    @Override
    public void printDocument(String document) {
        System.out.println("Printing: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("Scanning: " + document);
    }

    @Override
    public void sendFax(String document) {
        System.out.println("Sending fax: " + document);
    }

}
