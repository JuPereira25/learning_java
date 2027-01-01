package dataStructures;

import java.util.ArrayList;
import java.util.Collections;

public class sortList {
    public static void sort(){
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        // Collections.sort(cars);
        Collections.sort(cars, Collections.reverseOrder());

        for (String i : cars) {
            System.out.println(i);
        }
    }
}
