import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        // Task 1
        SimpleStorage<Integer> intStorage = new SimpleStorage<>();
        intStorage.add(10);
        intStorage.add(20);
        intStorage.printStorage();
        System.out.println("intStorage.get(0) = " + intStorage.get(0));

        SimpleStorage<String> strStorage = new SimpleStorage<>();
        strStorage.add("apple");
        strStorage.add("banana");
        strStorage.printStorage();
        System.out.println("strStorage.get(1) = " + strStorage.get(1));

        System.out.println("-----------------------------------");

        // Task 2
        List<Product> products = new ArrayList<>();
        products.add(new Product("A-100", "Milk", 39.99));
        products.add(new Product("A-101", "Bread", 19.50));
        products.add(new Product("A-100", "Meat", 250.99));
        products.add(new Product("A-102", "Cheese", 200.00));
        products.add(new Product("A-101", "Potato", 10.33));

        System.out.println("Original list:");
        for (Product p : products) System.out.println(p);

        System.out.println("-----------------------------------");

        // Task 3
        Collections.sort(products);
        System.out.println("Sorted by name:");
        for (Product p : products) System.out.println(p);

        System.out.println("-----------------------------------");

        // Task 4
        Set<Product> uniqueProducts = new HashSet<>(products);
        System.out.println("HashSet (duplicates removed by article):");
        for (Product p : uniqueProducts) System.out.println(p);
    }
}
