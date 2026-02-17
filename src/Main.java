public class Main {
    public static void main(String[] args) {
        // Task 1: Sales Tax Calculator
        // Given the price of a purchase, compute and output 5% sales tax

        double purchasePrice = 100.00;
        double salesTaxRate = 0.05;
        double salesTax;

        salesTax = purchasePrice * salesTaxRate;

        System.out.println("Purchase Price: $" + purchasePrice);
        System.out.println("Sales Tax Rate: " + (salesTaxRate * 100) + "%");
        System.out.println("Sales Tax: $" + salesTax);
        System.out.println("Total Amount: $" + (purchasePrice + salesTax));
    }
}
