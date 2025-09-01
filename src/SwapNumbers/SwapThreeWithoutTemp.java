package SwapNumbers;

public class SwapThreeWithoutTemp {
	public static void main(String[] args) {
        int a = 1, b = 2, c = 3;
        System.out.println("Before Swap: a=" + a + ", b=" + b + ", c=" + c);

        a = a + b + c;  
        b = a - (b + c); // b = old a
        c = a - (b + c); // c = old b
        a = a - (b + c); // a = old c

        System.out.println("After Swap: a=" + a + ", b=" + b + ", c=" + c);
    }
}
