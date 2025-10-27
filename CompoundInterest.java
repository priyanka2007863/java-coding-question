import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Principal (P): ");
        double P = sc.nextDouble();
        System.out.print("Annual rate (%) : ");
        double r = sc.nextDouble();
        System.out.print("Times compounded per year (n): ");
        int n = sc.nextInt();
        System.out.print("Years (t): ");
        double t = sc.nextDouble();

        double A = P * Math.pow(1 + (r/100.0)/n, n*t);
        System.out.println("Amount A = " + A);
        System.out.println("Compound Interest = " + (A - P));
        sc.close();
    }
}
