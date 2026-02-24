package Q5_ISP;

public class main {
    public static void main(String[] args) {
        printer myPrinter = new simplePrinter();
        myPrinter.printDocument("homework.pdf");

        multiFunctionPrinter myMFP = new multiFunctionPrinter();
        myMFP.printDocument("homework.pdf");
        myMFP.scan("homework.pdf");
        myMFP.sendFax("homework.pdf");
    }
}
