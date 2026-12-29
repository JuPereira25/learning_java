package javaErrors;
import java.io.FileOutputStream;
import java.io.IOException;

public class resources {
    public static void attempt(){
        try {
            FileOutputStream output = new FileOutputStream("filename.txt");
            output.write("Hello".getBytes());
            output.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
