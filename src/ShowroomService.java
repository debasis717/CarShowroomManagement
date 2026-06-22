import java.util.ArrayList;
import java.util.Scanner;

public class ShowroomService {

    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<Employee> employees = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();

    private SalesReport salesReport = new SalesReport();

    private Scanner sc = new Scanner(System.in);

    private int carCounter = 101;
    private int empCounter = 101;
    private int customerCounter = 101;
    private int billCounter = 101;

    // ================= CAR =================

    public void addCar() {

        System.out.print("Car Name: ");
        String name = sc.nextLine();

        System.out.print("Color: ");
        String color = sc.nextLine();

        System.out.print("Fuel Type: ");
        String fuel = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        sc.nextLine();

        System.out.print("Transmission: ");
        String transmission = sc.nextLine();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        sc.nextLine();

        String carId = "CAR" + carCounter++;

        cars.add(new Car(
                carId,
                name,
                color,
                fuel,
                price,
                transmission,
                stock
        ));

        System.out.println("Car Added Successfully.");
    }

    public void viewCars() {

        if(cars.isEmpty()) {
            System.out.println("No Cars Found.");
            return;
        }

        for(Car car : cars) {
            System.out.println(car);
            System.out.println("------------------------");
        }
    }

    public Car searchCar(String carId) {

        for(Car car : cars) {

            if(car.getCarId().equalsIgnoreCase(carId)) {
                return car;
            }
        }

        return null;
    }

    public void deleteCar() {

        System.out.print("Enter Car ID: ");
        String id = sc.nextLine();

        Car car = searchCar(id);

        if(car != null) {

            cars.remove(car);

            System.out.println("Car Deleted.");
        }
        else {
            System.out.println("Car Not Found.");
        }
    }

    // ================= EMPLOYEE =================

    public void addEmployee() {

        System.out.print("Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        String empId = "EMP" + empCounter++;

        employees.add(
                new Employee(
                        empId,
                        name,
                        age,
                        dept
                )
        );

        System.out.println("Employee Added.");
    }

    public void viewEmployees() {

        if(employees.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        employees.forEach(System.out::println);
    }

    // ================= CUSTOMER =================

    public void addCustomer() {

        System.out.print("Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        String customerId =
                "CUS" + customerCounter++;

        customers.add(
                new Customer(
                        customerId,
                        name,
                        phone
                )
        );

        System.out.println("Customer Added.");
    }

    public void viewCustomers() {

        if(customers.isEmpty()) {

            System.out.println("No Customers Found.");
            return;
        }

        customers.forEach(System.out::println);
    }

    public Customer searchCustomer(String id) {

        for(Customer customer : customers) {

            if(customer.getCustomerId()
                    .equalsIgnoreCase(id)) {

                return customer;
            }
        }

        return null;
    }

    // ================= BILLING =================

    public void generateBill() {

        if(cars.isEmpty()) {

            System.out.println("No Cars Available.");
            return;
        }

        if(customers.isEmpty()) {

            System.out.println("No Customers Available.");
            return;
        }

        System.out.print("Enter Customer ID: ");
        String customerId = sc.nextLine();

        Customer customer =
                searchCustomer(customerId);

        if(customer == null) {

            System.out.println("Customer Not Found.");
            return;
        }

        System.out.print("Enter Car ID: ");
        String carId = sc.nextLine();

        Car car = searchCar(carId);

        if(car == null) {

            System.out.println("Car Not Found.");
            return;
        }

        if(car.getStock() <= 0) {

            System.out.println("Out Of Stock.");
            return;
        }

        String billId =
                "INV" + billCounter++;

        Bill bill =
                new Bill(
                        billId,
                        customer,
                        car
                );

        bill.generateBill();

        car.reduceStock();

        salesReport.addSale(
                car.getPrice()
        );
    }

    // ================= SALES =================

    public void showSalesReport() {

        salesReport.showReport();
    }
}