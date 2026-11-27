import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class StudentRecord {

    private static final String FILE_NAME = "student.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Take the student's name, age and course
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        int age = readAge(sc);

        System.out.print("Enter course: ");
        String course = sc.nextLine().trim();

        try {
            // 2. Save the details into student.txt (overwrites any old record)
            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
                writer.println("Name: " + name);
                writer.println("Age: " + age);
                writer.println("Course: " + course);
            }
            System.out.println("\nDetails written to " + FILE_NAME);

            // 3. Read the file and display its contents
            System.out.println("\n--- File contents ---");
            displayFile();

            // 4. Append a new line to the existing file (true = append mode)
            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
                writer.println("Record saved successfully!");
            }

            System.out.println("\n--- File contents after appending ---");
            displayFile();

        } catch (FileNotFoundException e) {
            // 5. File-related exceptions
            System.out.println("Error: could not find or open the file '" + FILE_NAME + "'.");
        } catch (IOException e) {
            System.out.println("Error: a problem occurred while reading or writing the file: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    // Keeps asking until the user enters a valid whole number for age
    private static int readAge(Scanner sc) {
        while (true) {
            System.out.print("Enter student age: ");
            String input = sc.nextLine().trim();
            try {
                int age = Integer.parseInt(input);
                if (age > 0) {
                    return age;
                }
                System.out.println("Age must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Please enter a whole number.");
            }
        }
    }

    // Reads student.txt line by line and prints it
    private static void displayFile() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}