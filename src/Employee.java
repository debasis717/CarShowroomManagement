public class Employee {

    private String employeeId;
    private String employeeName;
    private int age;
    private String department;

    public Employee(String employeeId,
                    String employeeName,
                    int age,
                    String department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    @Override
    public String toString() {

        return "\nEmployee ID : " + employeeId +
                "\nName        : " + employeeName +
                "\nAge         : " + age +
                "\nDepartment  : " + department;
    }
}