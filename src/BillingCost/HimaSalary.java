package BillingCost;

public class HimaSalary {
	public static void main(String[] args) {
        double basic = 85000;

        // Allowances
        double ta = 0.15 * basic;
        double da = 0.20 * basic;
        double hra = 0.18 * basic;

        // Deductions
        double pf = 0.20 * basic;
        double tax = 0.25 * basic;

        // Gross & Net
        double gross = basic + ta + da + hra;
        double net = gross - (pf + tax);

        System.out.println("Basic Salary = " + basic);
        System.out.println("TA (15%) = " + ta);
        System.out.println("DA (20%) = " + da);
        System.out.println("HRA (18%) = " + hra);
        System.out.println("PF (20%) = " + pf);
        System.out.println("TAX (25%) = " + tax);
        System.out.println("Gross Amount = " + gross);
        System.out.println("Net Amount = " + net);
    }
}
