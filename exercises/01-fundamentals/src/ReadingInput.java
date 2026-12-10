import java.util.Scanner;

public class ReadingInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Age: ");
        byte age = scanner.nextByte();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.println("You are called " + name + " and you are " + age + " years old!");

        scanner.close();
    }
}
