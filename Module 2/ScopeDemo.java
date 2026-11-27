public class ScopeDemo {

    static void display() {
        int age = 20;
        System.out.println(age);
    }

    public static void main(String[] args) {
        display();

        // System.out.println(age); // Error!
    }
}