package Q8;

public class reportService {
    private dataRepository repository;

    public reportService(dataRepository repository) {
        this.repository = repository;
    }

    public void generateReport() {
        String salesData = repository.fetchSalesData();
        System.out.println("Generating report with the following data: " + salesData);
    }   
}
