
import java.util.HashMap;
import java.util.Scanner;

public class HashMapInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Rahul");
        students.put(102, "Ved");
        students.put(103, "Aryan");

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        if (students.containsKey(id)) {
            System.out.println("Student Name: " + students.get(id));
        } else {
            System.out.println("Student not found!");
        }

        sc.close();
    }
}
