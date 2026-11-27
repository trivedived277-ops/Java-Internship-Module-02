public class Employee {

    // Instance variables: each object has its own copy
    String name;
    int salary;

    // Static variables: shared by all Employee objects
    static String company = "TechSolutions";
    static int employeeCount = 0;

    // Constructor: runs every time a new Employee is created
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
        employeeCount++;
    }

    void displayDetails() {
        System.out.println("Employee: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Company: " + company);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Ved", 30000);
        Employee e2 = new Employee("Rahul", 35000);
        Employee e3 = new Employee("Aman", 40000);

        e1.displayDetails();
        System.out.println();

        e2.displayDetails();
        System.out.println();

        e3.displayDetails();
        System.out.println();

        System.out.println("Total employees: " + employeeCount);
    }
}