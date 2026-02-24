package Q8;

public class main {
    public static void main(String[] args) {
        dataRepository mySQLRepo = new mySQLDatabase();
        reportService reportService = new reportService(mySQLRepo);
        reportService.generateReport();
    }
}
