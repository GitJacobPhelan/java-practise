import java.util.Locale;
import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {
        // FOR LOOP
        for (int i = 0; i < 5; i++)
            System.out.println("Hello World! " + i);

        // WHILE LOOP
        Scanner scanner = new Scanner(System.in);
        String input = "";
        while (true) {
            System.out.println("Input: ");
            input = scanner.next().toLowerCase();
            if (input.equals("pass"))
                continue;
            if (input.equals("quit"))
                break;
            System.out.println(input);
        }

        // FOR LOOP ARRAY
        String[] fruits = {"Apple", "Mango", "Orange"};

        for (int n = 0; n < fruits.length; n++)
            System.out.println(fruits[n]);

        // FOR-EACH LOOP ARRAY
        for (String fruit : fruits)
            System.out.println(fruit);

    }
}
