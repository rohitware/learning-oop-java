package lesson02.constructors;

public class Employee {
    int id;
    String name;
    double salary;


    // Parameterized constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee(101, "Amit", 50000.0);
        Employee emp2 = new Employee(102, "Rahul", 60000.0);
        Employee emp3 = new Employee(103, "Priya", 70000.0);

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
    }
}
