
package lesson02.constructors;

public class ParameterizedConstructor {

    String name;
    int age;

    // Parameterized constructor
    public ParameterizedConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        ParameterizedConstructor student1 =
            new ParameterizedConstructor("Alice", 20);

        ParameterizedConstructor student2 =
            new ParameterizedConstructor("Bob", 22);

        student1.displayDetails();
        student2.displayDetails();
    }
}
