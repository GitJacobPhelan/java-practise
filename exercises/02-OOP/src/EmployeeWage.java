public class EmployeeWage {

    public static void main(String[] args) {
        var employee = new Employee(50_000, 20);
        new Employee(10_000);
        Employee.printNumberOfEmployees();
        int wage = employee.calculateWage();
        int wage2= employee.calculateWage(60);
        System.out.println(wage);
        System.out.println(wage2);

        // var browser = new Browser();
        // browser.navigate("3 The Street");
    }
}
