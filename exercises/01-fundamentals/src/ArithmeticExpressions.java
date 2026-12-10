public class ArithmeticExpressions {

    public static void main(String[] args) {
        final float PI = 3.14F;
        double result = (double)10 / (double)3;

        int x = 1;
        x += 2;
        System.out.println(result);
        System.out.println(x);

        // Casting
        double numOne = 1.1;
        int numTwo = (int)numOne + 2;
        System.out.println(numTwo);

        String numThree = "1";
        int numFour = Integer.parseInt(numThree) + 2;
        System.out.println(numFour);
    }
}
