import java.text.NumberFormat;

public class FormattingNumbers {

    public static void main(String[] args) {
        // Without method chaining
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String result = currency.format(1234567.891);
        System.out.println(result);

        // With method chaining
        String resultTwo = NumberFormat.getPercentInstance().format(0.1);
        System.out.println(resultTwo);
    }
}
