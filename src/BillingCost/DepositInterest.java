package BillingCost;

public class DepositInterest {
	public static void main(String[] args) {
        double principal = 500000;
        int time = 5; // years
        double rate = 6.8; // %

        double interest = (principal * time * rate) / 100;
        double finalAmount = principal + interest;

        System.out.println("Principal = " + principal);
        System.out.println("Time = " + time + " years");
        System.out.println("Rate = " + rate + "%");
        System.out.println("Interest Amount = " + interest);
        System.out.println("Final Amount = " + finalAmount);
    }
}
