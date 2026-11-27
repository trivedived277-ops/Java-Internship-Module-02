
import java.util.HashSet;

public class HashSetDemo {

    public static void main(String[] args) {

        HashSet<String> students = new HashSet<>();

        // Adding students
        students.add("Rahul");
        students.add("Ved");
        students.add("Aryan");
        students.add("Karan");

        // Adding duplicate values
        students.add("Ved");
        students.add("Rahul");

        // Display all students
        System.out.println("Students: " + students);

        // Check whether a student exists
        System.out.println("Is Ved registered? "
                + students.contains("Ved"));

        // Remove a student
        students.remove("Karan");

        // Total students
        System.out.println("Total students: " + students.size());
    }
}
