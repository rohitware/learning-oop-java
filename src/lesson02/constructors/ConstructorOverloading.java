package lesson02.constructors;

public class ConstructorOverloading {
    String name;
    int age;

    // no argument constructor
    public ConstructorOverloading() {
        this.name = "Unknown";
        this.age = 0;
    }
  // Constructor with one parameter
    public ConstructorOverloading(String name) {
        this.name = name;
        age = 18;
    }

    // Constructor with two parameters
    public ConstructorOverloading(String name, int age) {
        this.name = name;
        this.age = age;
    }

     public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
public static void main(String[] args) {

        ConstructorOverloading student1 =
            new ConstructorOverloading();

        ConstructorOverloading student2 =
            new ConstructorOverloading("Rohit");

        ConstructorOverloading student3 =
            new ConstructorOverloading("Amar", 22);

        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}


