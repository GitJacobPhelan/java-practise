public class CreatingClasses {

    public static void main(String[] args) {
        var testBox1 = new TextBox();
        testBox1.setText("Box 1");
        System.out.println(testBox1.text.toUpperCase());

        var textBox2 = new TextBox();
        textBox2.setText("Box 2");
        System.out.println(textBox2.text);
    }
}
