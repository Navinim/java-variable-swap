package BillingCost;

public class JioFiberPlan {
	public static void main(String[] args) {
        double cost = 699;
        double gst = 0.18 * cost; // 18% GST
        double finalCost = cost + gst;

        System.out.println("Base Plan Cost = " + cost);
        System.out.println("GST (18%) = " + gst);
        System.out.println("Final Plan Cost = " + finalCost);
    }
}
