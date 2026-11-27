
import java.io.FileWriter;
import java.io.IOException;

public class FileWriteDemo {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Student Name: Ved\n");
            writer.write("Course: Computer Science\n");
            writer.write("Subject: Java Programming\n");

            writer.close();

            System.out.println("File written successfully!");
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
