public class MortgageCalculator {
    final static byte MONTHS_IN_YEAR = 12;
    final static byte PERCENT = 100;

    public static double calculateBalance(
            int principal,
            float annualInterestRate,
            byte period,
            short numberOfPaymentsMade) {

        float monthlyInterestRate = getMonthlyInterestRate(annualInterestRate);
        short numberOfPayments = getNumberOfPayments(period);

        double balance = principal
                * (Math.pow(1 + monthlyInterestRate, numberOfPayments) - Math.pow(1 + monthlyInterestRate, numberOfPaymentsMade))
                / (Math.pow(1 + monthlyInterestRate, numberOfPayments) - 1);

        return balance;
    }

    public static double calculateMortgage(
            int principal,
            float annualInterestRate,
            byte period) {

        float monthlyInterestRate = getMonthlyInterestRate(annualInterestRate);
        short numberOfPayments = getNumberOfPayments(period);

        double mortgage = principal
                * (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfPayments))
                / (Math.pow(1 + monthlyInterestRate, numberOfPayments) -1);

        return mortgage;
    }

    private static float getMonthlyInterestRate(float annualInterestRate) {
        return annualInterestRate / PERCENT / MONTHS_IN_YEAR;
    }

    private static short getNumberOfPayments(byte period) {
        return (short)(period * MONTHS_IN_YEAR);
    }
}
