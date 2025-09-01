package BillingCost;

public class SalaryTax {
	public static void main(String[] args) {
        double salary = 85000;
        double tax = 0.20 * salary; // 20% tax
        double netSalary = salary - tax;

        System.out.println("Salary = " + salary);
        System.out.println("Tax (20%) = " + tax);
        System.out.println("Net Salary After Tax = " + netSalary);
    }
}
