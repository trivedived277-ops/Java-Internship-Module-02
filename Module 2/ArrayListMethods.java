import java.util.ArrayList;

public class ArrayListMethods {

    public static void main(String[] args) {

        ArrayList<String> players = new ArrayList<>();

        players.add("Ronaldo");
        players.add("Messi");
        players.add("Maldini");

        System.out.println(players.get(0));

        players.set(1, "Neymar");

        players.remove("Maldini");

        System.out.println(players);
        System.out.println("Size: " + players.size());
        System.out.println(players.contains("Ronaldo"));
    }
}