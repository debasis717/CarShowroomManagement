public class Bill {

    private String billId;
    private Customer customer;
    private Car car;

    private final double GST = 18;

    public Bill(String billId,
                Customer customer,
                Car car) {

        this.billId = billId;
        this.customer = customer;
        this.car = car;
    }

    public void generateBill() {

        double gstAmount =
                (car.getPrice() * GST) / 100;

        double total =
                car.getPrice() + gstAmount;

        System.out.println("\n================================");
        System.out.println("        CAR PURCHASE BILL");
        System.out.println("================================");

        System.out.println("Bill ID      : " + billId);
        System.out.println("Customer     : "
                + customer.getCustomerName());

        System.out.println("Car          : "
                + car.getCarName());

        System.out.println("Base Price   : ₹"
                + car.getPrice());

        System.out.println("GST (18%)    : ₹"
                + gstAmount);

        System.out.println("Total Amount : ₹"
                + total);

        System.out.println("================================");
    }
}