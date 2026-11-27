
import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        // Adding students
        students.put(101, "Rahul");
        students.put(102, "Ved");
        students.put(103, "Aryan");
        students.put(104, "Karan");

        // Displaying all students
        System.out.println(students);

        // Getting a student
        System.out.println("Student 102: " + students.get(102));

        // Checking a key
        System.out.println("Does ID 103 exist? "
                + students.containsKey(103));

        // Removing a student
        students.remove(104);

        // Total students
        System.out.println("Total students: " + students.size());
    }
}
