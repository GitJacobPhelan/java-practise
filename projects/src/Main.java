public class Main {

    public static void main(String[] args) {
        int principal = (int) ConsoleInput.readNumber("Principal (£1K - £1M): ", 1000, 1_000_000);
        float annualInterestRate = (float) ConsoleInput.readNumber("Annual Interest Rate: ", 1, 30);
        byte period = (byte) ConsoleInput.readNumber("Period (Years): ", 1, 30);

        Mortgage mortgage = new Mortgage(principal, annualInterestRate, period);

        MortgageReport.printMortgage(principal, annualInterestRate, period);
        MortgageReport.printPaymentSchedule(period, principal, annualInterestRate);
    }
}
