public class Methods {

    public static void main(String[] args) {
        String message = greetUser("Jacob", "Cook");
        System.out.println(message);
    }

    public static String greetUser(String firstName, String lastName) {
        return "Hello " + firstName + " " + lastName;
    }
}
