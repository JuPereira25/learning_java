package dataStructures;
import java.util.HashSet;

public class hashSet {
    public static void Hash(){
        HashSet<String> cars = new HashSet<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate
        cars.add("Mazda");
        cars.contains("Mazda"); // check whether an element exists
        System.out.println(cars);
    }
}
