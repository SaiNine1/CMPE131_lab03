package Q3_ocp;

public class main {
    public static void main(String[] args) {
        double price = 100.0;

        discountService regularDiscount = new discountService(new RegularDiscount());
        discountService vipDiscount = new discountService(new vipDiscount());
        discountService newYearSaleDiscount = new discountService(new newYearSaleDiscount());
        discountService studentDiscount = new discountService(new studentDiscount());

        System.out.println("Original Price: $" + price);
        System.out.println("Regular Discount Price: $" + regularDiscount.applyDiscount(price));
        System.out.println("VIP Discount Price: $" + vipDiscount.applyDiscount(price));
        System.out.println("New Year Sale Discount Price: $" + newYearSaleDiscount.applyDiscount(price));
        System.out.println("Student Discount Price: $" + studentDiscount.applyDiscount(price));
    }
}
