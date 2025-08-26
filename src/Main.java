
public class Main {
    public static void main(String[] args) {

        double basedSalary = InputHelper.inputDecimal("Enter salary");
        int overtime = InputHelper.inputOvertime("Enter overtime hours");

        double totalSalary = 0;
        if (overtime > 40) {
            totalSalary = (basedSalary * 1.5) + (overtime * 8);
        }else {
            totalSalary = basedSalary + (overtime * 8);
        }

        System.out.printf("Based Salary = %.2f, Overtime Hours = %d \n", basedSalary, overtime);
        System.out.printf("Total Salary = %.2f", totalSalary);
    }
}