// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("John Mensah", "E001", 3000),
            new HourlyEmployee("Ama Boateng", "E002", 20, 180),
            new CommissionEmployee("Kwame Asare", "E003", 2000, 10000, 0.05),
            new Intern("Akosua Mensimah", "E004")
        };

        System.out.println("EMPLOYEE PAYROLL");

        for (Employee employee : staff) {
            Payroll.describe(employee);
            System.out.println("-----------------------------");
        }

        System.out.println("TOTAL PAYROLL: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("10% BONUS: GHS "
                + Payroll.calculateBonus(staff[0]));

        System.out.println("15% BONUS: GHS "
                + Payroll.calculateBonus(staff[0], 15));
    }
}
