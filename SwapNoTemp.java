public class SwapNoTemp {
    public static void main(String[] args) {
        int a = 5, b = 8;
        System.out.println("Before: a=" + a + " b=" + b);
        a = a + b; // a = 13
        b = a - b; // b = 5
        a = a - b; // a = 8
        System.out.println("After:  a=" + a + " b=" + b);
    }
}
