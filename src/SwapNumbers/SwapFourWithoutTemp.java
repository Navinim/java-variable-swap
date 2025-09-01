package SwapNumbers;

public class SwapFourWithoutTemp {
	public static void main(String[] args) {
        int a = 1, b = 2, c = 3, d = 4;
        System.out.println("Before Swap: a=" + a + ", b=" + b + ", c=" + c + ", d=" + d);

        a = a + b + c + d;  
        b = a - (b + c + d); // b = old a
        c = a - (b + c + d); // c = old b
        d = a - (b + c + d); // d = old c
        a = a - (b + c + d); // a = old d

        System.out.println("After Swap: a=" + a + ", b=" + b + ", c=" + c + ", d=" + d);
    }
}
