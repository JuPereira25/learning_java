package dataStructures;
import java.util.ArrayList;
import java.util.Collections;

public class arrayList {
    public static void list() {
        ArrayList<String> cars = new ArrayList<String>(); // Create an ArrayList object
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        Collections.sort(cars);
        for (String i : cars) {
            System.out.println(i);
    }
    }
}
