public class MathClass {

    public static void main(String[] args) {
        int result = Math.round(1.1F);
        System.out.println(result);

        int resultTwo = (int)Math.ceil(1.1F);
        System.out.println(resultTwo);

        int resultThree = (int)Math.floor(1.1F);
        System.out.println(resultThree);

        int resultFour = Math.max(1, 2); // or Math.min for the smallest number
        System.out.println(resultFour);

        int resultFive = (int) (Math.random() * 100);
        System.out.println(resultFive);

    }
}
