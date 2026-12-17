public class Mortgage {
    private final int principal;
    private final double annualInterestRate;
    private final int period;

    public Mortgage(int principal, double annualInterestRate, int period) {
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.period = period;
    }
}
