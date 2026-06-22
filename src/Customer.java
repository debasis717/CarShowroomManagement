public class Customer {

    private String customerId;
    private String customerName;
    private String phone;

    public Customer(String customerId,
                    String customerName,
                    String phone) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phone = phone;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {

        return "\nCustomer ID : " + customerId +
                "\nName        : " + customerName +
                "\nPhone       : " + phone;
    }
}