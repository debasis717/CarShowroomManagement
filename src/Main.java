import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ShowroomService service =
                new ShowroomService();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" CAR SHOWROOM MANAGEMENT SYSTEM ");
            System.out.println("=================================");

            System.out.println("1. Add Car");
            System.out.println("2. View Cars");

            System.out.println("3. Add Employee");
            System.out.println("4. View Employees");

            System.out.println("5. Add Customer");
            System.out.println("6. View Customers");

            System.out.println("7. Generate Bill");

            System.out.println("8. Sales Report");

            System.out.println("9. Delete Car");

            System.out.println("0. Exit");

            System.out.print("\nEnter Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:
                    service.addCar();
                    break;

                case 2:
                    service.viewCars();
                    break;

                case 3:
                    service.addEmployee();
                    break;

                case 4:
                    service.viewEmployees();
                    break;

                case 5:
                    service.addCustomer();
                    break;

                case 6:
                    service.viewCustomers();
                    break;

                case 7:
                    service.generateBill();
                    break;

                case 8:
                    service.showSalesReport();
                    break;

                case 9:
                    service.deleteCar();
                    break;

                case 0:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while(choice != 0);
    }
}