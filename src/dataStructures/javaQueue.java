package dataStructures;

import java.util.LinkedList;
import java.util.Queue;

public class javaQueue {
    public static void queueList(){
        Queue<String> queue = new LinkedList<>();

        queue.add("Ana");
        queue.add("Carlos");
        queue.add("Pedro");

        System.out.println(queue.poll());
    }
}
