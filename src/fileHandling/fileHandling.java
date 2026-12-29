package fileHandling;
import java.io.File; // Import the File class
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException; // Import IOException to handle errors
import java.util.Scanner;

public class fileHandling {
    public static void main(String[] args){
        File myObj = new File("filename.txt");
        if (myObj.delete()) {
            System.out.println("Deleted the file: " + myObj.getName());
        } else {
            System.out.println("Failed to delete the file.");
        }
//        try (Scanner myReader = new Scanner(myObj)){
//            // Create File
////            File myObj = new File("FileName.txt"); // Create File Object
////            if (myObj.createNewFile()) {
////                System.out.println("File created: " + myObj.getName());
////            } else {
////                System.out.println("File already exists.");
////            }
//
//             // Write File
////            FileWriter myWriter = new FileWriter("filename.txt");
////            myWriter.write("Files in Java might be tricky, but it is fun enough!");
////            myWriter.close();
////            System.out.println("Successfully wrote to the file.");
//
//            // Read File
//            while (myReader.hasNextLine()) {
//                String data = myReader.nextLine();
//                System.out.println(data);
//            }
//        } catch (FileNotFoundException e) {
//            System.out.println("An error occurred.");
//            e.printStackTrace();
//        }
        Info(myObj);
        }

        // get info
    static void Info(File myObj) {
        if(myObj.exists()) {
            System.out.println("File name: " + myObj.getName());
            System.out.println("Absolute path: " + myObj.getAbsolutePath());
            System.out.println("Writeable: " + myObj.canWrite());
            System.out.print("Readable " + myObj.canRead());
            System.out.println("File size in bytes " + myObj.length());
        } else {
            System.out.println("The file does not exist.");
        }
    }

}
