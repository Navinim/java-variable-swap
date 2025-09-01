package BillingCost;

public class DominosBill {
	 public static void main(String[] args) {
	        double pizzaPrice = 399.0;
	        int qty = 2;
	        double total = pizzaPrice * qty;

	        double discount = 0.20 * total; // 20% discount
	        double finalBill = total - discount;

	        System.out.println("Total Bill (Before Discount) = " + total);
	        System.out.println("Discount (20%) = " + discount);
	        System.out.println("Final Bill Amount = " + finalBill);
	    }
}
