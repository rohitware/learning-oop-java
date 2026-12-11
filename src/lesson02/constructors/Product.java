package lesson02.constructors;

public class Product {
    int id;
    String name;
    int price;
    boolean available;
public static void main(String[] args) {

        Product obj = new Product();

        System.out.println("Id: " + obj.id);
        System.out.println("Name: " + obj.name);
        System.out.println("Price: " + obj.price);
        System.out.println("Available: " + obj.available);
    }
}
