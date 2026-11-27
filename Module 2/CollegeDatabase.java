import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CollegeDatabase {

    // Key = student ID, Value = student name
    static HashMap<Integer, String> students = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    // Reads a whole line and converts it to int. Returns -1 if it isn't a number.
    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void addStudent() {
        int id = readInt("Enter student ID: ");
        if (id < 0) {
            System.out.println("Error: ID must be a positive number.");
            return;
        }
        if (students.containsKey(id)) {
            System.out.println("Error: ID " + id + " already exists (" + students.get(id) + ").");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        students.put(id, name);
        System.out.println(name + " added with ID " + id + ".");
    }

    static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("--- Student Records ---");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }
    }

    static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        String name = students.get(id);

        if (name == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            System.out.println("Found -> ID: " + id + " | Name: " + name);
        }
    }

    static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        if (!students.containsKey(id)) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        System.out.print("Enter new name: ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        String oldName = students.put(id, newName);
        System.out.println("Updated ID " + id + ": " + oldName + " -> " + newName);
    }

    static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        String removed = students.remove(id);

        if (removed == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            System.out.println(removed + " (ID " + id + ") removed.");
        }
    }

    static void countStudents() {
        System.out.println("Total students: " + students.size());
    }

    public static void main(String[] args) {
        // Task 2: add five students to start with
        students.put(101, "Ved");
        students.put(102, "Rahul");
        students.put(103, "Aman");
        students.put(104, "Priya");
        students.put(105, "Neha");

        int choice;

        do {
            System.out.println();
            System.out.println("===== COLLEGE DATABASE =====");
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Count Students");
            System.out.println("7. Exit");
            System.out.println();

            choice = readInt("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    countStudents();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 7.");
            }

        } while (choice != 7);

        scanner.close();
    }
}