package Q8;

public class mySQLDatabase implements dataRepository {
    @Override
    public String fetchSalesData() {
        System.out.println("Fetching sales data from MySQL database...");
        return "Sales data from MySQL database";
    }

}
