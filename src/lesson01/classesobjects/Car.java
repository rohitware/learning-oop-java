package lesson01.classesobjects;

public class Car {
    // ---- Fields: the DATA each object holds ----
    String brand;
    String color;
    int speed;   // current speed in km/h

    // ---- Constructor: runs when you create an object ----
    public Car(String brand, String color) {
        this.brand = brand;
        this.color = color;
        this.speed = 0;   // every new car starts at 0
    }

    // ---- Methods: what an object can DO ----
    public void accelerate(int amount) {
        speed = speed + amount;
        System.out.println(brand + " accelerates to " + speed + " km/h");
    }

    public void brake(int amount) {
        speed = speed - amount;
        if (speed < 0) speed = 0;
        System.out.println(brand + " slows to " + speed + " km/h");
    }

    public void describe() {
        System.out.println("A " + color + " " + brand + " going " + speed + " km/h");
    }

    // ---- main: creates objects and uses them ----
    public static void main(String[] args) {
        // Class = blueprint.  Object = an actual thing built from it.
        Car car1 = new Car("Toyota", "red");
        Car car2 = new Car("BMW", "black");

        car1.describe();      // A red Toyota going 0 km/h
        car2.describe();      // A black BMW going 0 km/h

        car1.accelerate(60);  // Toyota → 60
        car2.accelerate(120); // BMW → 120

        car1.brake(20);       // Toyota → 40

        car1.describe();      // A red Toyota going 40 km/h
        car2.describe();      // A black BMW going 120 km/h
    }
}