import java.text.NumberFormat;

public class Main {

    public static void main(String[] args) {
        int principal = (int) ConsoleInput.readNumber("Principal (£1K - £1M): ", 1000, 1_000_000);
        float annualInterestRate = (float) ConsoleInput.readNumber("Annual Interest Rate: ", 1, 30);
        byte period = (byte) ConsoleInput.readNumber("Period (Years): ", 1, 30);

        printMortgage(principal, annualInterestRate, period);
        printPaymentSchedule(period, principal, annualInterestRate);

    }

    private static void printMortgage(int principal, float annualInterestRate, byte period) {
        double mortgage = MortgageCalculator.calculateMortgage(principal, annualInterestRate, period);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println();
        System.out.println("MORTGAGE");
        System.out.println("--------");
        System.out.println("Monthly Payments: " + mortgageFormatted);
    }

    private static void printPaymentSchedule(byte period, int principal, float annualInterestRate) {
        System.out.println();
        System.out.println("PAYMENT SCHEDULE");
        System.out.println("----------------");
        for (short month = 1; month <= period * MortgageCalculator.MONTHS_IN_YEAR; month++) {
            double balance = MortgageCalculator.calculateBalance(principal, annualInterestRate, period, month);
            System.out.println(NumberFormat.getCurrencyInstance().format(balance));
        }
    }

}
