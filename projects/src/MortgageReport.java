import java.text.NumberFormat;

public class MortgageReport {

    public static void printMortgage(Mortgage mortgage) {
        double monthlyPayment = mortgage.calculateMonthlyPayment();
        String mortgageFormatted = formatCurrency(monthlyPayment);
        System.out.println();
        System.out.println("MORTGAGE");
        System.out.println("--------");
        System.out.println("Monthly Payments: " + mortgageFormatted);
    }

    public static void printPaymentSchedule(Mortgage mortgage) {
        System.out.println();
        System.out.println("PAYMENT SCHEDULE");
        System.out.println("----------------");
        for (int month = 1; month <= mortgage.getNumberOfPayments(); month++) {
            double balance = mortgage.calculateBalance(month);
            System.out.println(formatCurrency(balance));
        }
    }

    private static String formatCurrency(double amount) {
        return NumberFormat.getCurrencyInstance().format(amount);
    }

}
