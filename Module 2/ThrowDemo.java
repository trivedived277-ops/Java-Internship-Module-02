
public class ThrowDemo {

    public static void checkAge(int age) {

        if (age < 18) {
            throw new IllegalArgumentException(
                "You must be 18 or older!"
            );
        }

        System.out.println("Access granted!");
    }

    public static void main(String[] args) {
        checkAge(16);
    }
}
