// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 3 - Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static void describe(Employee e) {

        System.out.println(e);

        if (e instanceof HourlyEmployee hourly) {
            System.out.println("Hours Worked: " + hourly.getHoursWorked());

        } else if (e instanceof CommissionEmployee commission) {
            System.out.println("Sales Total: " + commission.getSalesTotal());

        } else {
            System.out.println("Fixed Monthly Pay: GHS " + e.calculatePay());
        }
    }
}
