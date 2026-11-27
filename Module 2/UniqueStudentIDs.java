import java.util.HashSet;
import java.util.Scanner;

public class UniqueStudentIDs {

    public static void main(String[] args) {

        // 1. Create a HashSet of integer student IDs
        HashSet<Integer> studentIds = new HashSet<>();

        // 2 & 3. Add 7 unique IDs, then intentionally add 2 duplicates (102 and 105)
        int[] idsToRegister = {101, 102, 103, 104, 105, 106, 107, 102, 105};

        System.out.println("=== Registering Students ===");
        for (int id : idsToRegister) {
            // add() returns false if the ID is already in the set
            if (studentIds.add(id)) {
                System.out.println("Registered ID: " + id);
            } else {
                System.out.println("Duplicate ignored: " + id);
            }
        }

        // 4. Display all unique IDs
        System.out.println("\n=== Unique Student IDs ===");
        System.out.println(studentIds);

        // 5. Check whether ID 105 exists
        System.out.println("\n=== Search ===");
        if (studentIds.contains(105)) {
            System.out.println("ID 105 exists in the registration system.");
        } else {
            System.out.println("ID 105 was not found.");
        }

        // 6. Remove one student ID
        System.out.println("\n=== Removal ===");
        if (studentIds.remove(103)) {
            System.out.println("ID 103 has been removed.");
        } else {
            System.out.println("ID 103 was not found, nothing removed.");
        }

        // 7. Display the total number of registered students
        System.out.println("\nTotal registered students: " + studentIds.size());

        // ---------------- Bonus challenge ----------------
        System.out.println("\n=== Bonus: Enter 5 Student IDs ===");
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> userIds = new HashSet<>();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter student ID " + i + ": ");

            // Guard against non-numeric input
            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number: ");
                sc.next();
            }
            int id = sc.nextInt();

            if (!userIds.add(id)) {
                System.out.println("  -> " + id + " was already entered, duplicate removed.");
            }
        }
        sc.close();

        System.out.println("\nUnique IDs you entered: " + userIds);
        System.out.println("Total unique IDs: " + userIds.size());
    }
}