
package lesson02.constructors;

public class DefaultConstructor {

    String name;
    int age;
    double salary;
    boolean active;

    public static void main(String[] args) {

        DefaultConstructor obj = new DefaultConstructor();

        System.out.println("Name: " + obj.name);
        System.out.println("Age: " + obj.age);
        System.out.println("Salary: " + obj.salary);
        System.out.println("Active: " + obj.active);
    }
}
