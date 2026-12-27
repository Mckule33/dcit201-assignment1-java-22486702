/*
 Name: Mawulawoe Kodjo Kulekpo
 Student ID: 22486702
 Question: 3 - Polymorphism
*/

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Martha", "ST001", 3500.00),
            new HourlyEmployee("Kofi", "ST002", 20.00, 170),
            new CommissionEmployee("Owusua", "ST003",
                    2000.00, 10000.00, 0.05),
            new Intern("Boamah", "ST004")
        };

        // Print each employee's details
        System.out.println("EMPLOYEE PAYROLL");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Both bonus methods
        System.out.printf("%nMartha's 10%% Bonus: GHS %.2f%n",
            Payroll.calculateBonus(staff[0]));

        System.out.printf("Martha's 15%% Bonus: GHS %.2f%n",
            Payroll.calculateBonus(staff[0], 15));
        // Describe every employee
        System.out.println("\nEMPLOYEE DESCRIPTIONS");
        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}