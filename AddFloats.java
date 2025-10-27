import java.util.Scanner;

public class AddFloats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first float: ");
        double x = sc.nextDouble();
        System.out.print("Enter second float: ");
        double y = sc.nextDouble();
        System.out.println("Sum = " + (x + y));
        sc.close();
    }
}
