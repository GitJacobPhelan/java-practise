public class IfStatements {

    public static void main(String[] args) {
        int temperature = 32;
        if (temperature > 30) {
            System.out.println("It's a hot day!");
            System.out.println("Drink plenty of water.");
        }
        else if (temperature > 20)
            System.out.println("It's a beautiful day!");
        else
            System.out.println("It's a cold day!");

        int income = 120_000;
        boolean hasHighIncome = (income > 100_000);

        System.out.println(hasHighIncome);

        // Ternary operator
        int pay = 120_000;
        String className = income > 100_000 ? "First" : "Economy";

        System.out.println(className);
    }
}
