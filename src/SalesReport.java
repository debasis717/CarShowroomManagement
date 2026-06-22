public class SalesReport {

    private int totalCarsSold;
    private double totalRevenue;

    public void addSale(double amount) {

        totalCarsSold++;
        totalRevenue += amount;
    }

    public void showReport() {

        System.out.println("\n========== SALES REPORT ==========");

        System.out.println("Cars Sold    : "
                + totalCarsSold);

        System.out.println("Revenue      : ₹"
                + totalRevenue);

        System.out.println("==================================");
    }
}