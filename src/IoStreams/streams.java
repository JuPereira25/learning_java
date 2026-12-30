package IoStreams;
import java.io.*;

public class streams {
    public static void main(String[] args) {
        String text = "\nAppended text!";
        // Read a Text File
//        try (FileInputStream input = new FileInputStream("filename.txt")) {
//            int i;
//            while ((i = input.read()) != -1) {
//                System.out.print((char) i);
//            }
//        } catch (IOException e) {
//            System.out.println("Error reading file.");
//        }

        // Copy a Binary File
//        try (FileInputStream input = new FileInputStream("image.jpg");
//             FileOutputStream output = new FileOutputStream("copy.jpg")) {
//
//            int i;
//            while ((i = input.read()) != -1) {
//                output.write(i);
//            }
//            System.out.println("File copied successfully.");
//        } catch (IOException e) {
//            System.out.println("Error handling file.");
//        }

        // Append to a File
//        try (FileOutputStream output = new FileOutputStream("filename.txt", true)) {
//            output.write(text.getBytes());
//            System.out.println("Successfully appended to file.");
//        } catch (IOException e) {
//            System.out.println("Error writing file.");
//            e.printStackTrace();
//        }

//        // Read a Text File
//        try (BufferedReader br = new BufferedReader(new FileReader("filename.txt"))) {
//            String line;
//            while((line = br.readLine()) != null){
//                System.out.println(line);
//            }
//        } catch (IOException e) {
//            System.out.println("Error reading file.");
//        }

        // Write to a Text File
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt"))){
            bw.write("First line");
            bw.newLine();
            bw.write("Second line");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
