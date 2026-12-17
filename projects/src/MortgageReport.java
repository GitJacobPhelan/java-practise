import java.text.NumberFormat;

public class MortgageReport {

    public static void printMortgage(int principal, float annualInterestRate, byte period) {
        double mortgage = MortgageCalculator.calculateMortgage(principal, annualInterestRate, period);
        String mortgageFormatted = formatCurrency(mortgage);
        System.out.println();
        System.out.println("MORTGAGE");
        System.out.println("--------");
        System.out.println("Monthly Payments: " + mortgageFormatted);
    }

    public static void printPaymentSchedule(byte period, int principal, float annualInterestRate) {
        System.out.println();
        System.out.println("PAYMENT SCHEDULE");
        System.out.println("----------------");
        for (short month = 1; month <= period * MortgageCalculator.MONTHS_IN_YEAR; month++) {
            double balance = MortgageCalculator.calculateBalance(principal, annualInterestRate, period, month);
            System.out.println(formatCurrency(balance));
        }
    }

    private static String formatCurrency(double amount) {
        return NumberFormat.getCurrencyInstance().format(amount);
    }

}
