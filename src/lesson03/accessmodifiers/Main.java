
package lesson03.accessmodifiers;

public class Main {

    public static void main(String[] args) {

        Person person = new Person();

        // Compilation error
        // System.out.println(person.password);

        // Default access
        System.out.println(person.name);

        // Protected access
        System.out.println(person.age);

        // Public access
        System.out.println(person.city);
    }
}
