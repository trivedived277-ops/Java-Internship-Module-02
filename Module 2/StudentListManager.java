import java.util.ArrayList;
import java.util.Scanner;

public class StudentListManager {

    static ArrayList<String> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        students.add(name);
        System.out.println(name + " added successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the list.");
            return;
        }

        System.out.println("--- Student List ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    static void searchStudent() {
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine().trim();

        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).equalsIgnoreCase(name)) {
                System.out.println(students.get(i) + " found at position " + (i + 1) + ".");
                found = true;
            }
        }

        if (!found) {
            System.out.println(name + " not found.");
        }
    }

    static void removeStudent() {
        System.out.print("Enter name to remove: ");
        String name = scanner.nextLine().trim();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).equalsIgnoreCase(name)) {
                String removed = students.remove(i);
                System.out.println(removed + " removed successfully.");
                return;
            }
        }

        System.out.println(name + " not found.");
    }

    static void totalStudents() {
        System.out.println("Total students: " + students.size());
    }

    public static void main(String[] args) {
        int choice = 0;

        do {
            System.out.println();
            System.out.println("===== STUDENT MANAGER =====");
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Total Students");
            System.out.println("6. Exit");
            System.out.println();
            System.out.print("Enter choice: ");

            String input = scanner.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                choice = 0;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    removeStudent();
                    break;
                case 5:
                    totalStudents();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 6.");
            }

        } while (choice != 6);

        scanner.close();
    }
}