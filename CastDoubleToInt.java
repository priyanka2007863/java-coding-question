public class CastDoubleToInt {
    public static void main(String[] args) {
        double d = 123.987;
        int i = (int) d; // fractional part truncated
        System.out.println("double: " + d);
        System.out.println("int (after cast): " + i);
    }
}
