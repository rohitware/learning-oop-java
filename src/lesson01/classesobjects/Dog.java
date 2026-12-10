package lesson01.classesobjects;

public class Dog {
    // Fields (state)
    String name;
    int age;
    // Constructor
    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Methods (behavior)
    public void bark() {
        System.out.println(name + " says: Woof!");
    }

    public void birthday() {
        age = age + 1;
        System.out.println(name + " is now " + age + " years old.");
    }

    public static void main(String[] args) {
        Dog d1 = new Dog("Rex", 3);
        Dog d2 = new Dog("Buddy", 5);

        d1.bark();
        d2.bark();
        d1.birthday();
        d2.birthday();
    }
}