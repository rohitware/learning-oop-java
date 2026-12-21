
package lesson03.accessmodifiers;

public class Person {

    private String password = "demo123";

    String name = "Alice";

    protected int age = 25;

    public String city = "Pune";

    public void displayDetails() {
        System.out.println(password);
        System.out.println(name);
        System.out.println(age);
        System.out.println(city);
    }
}
