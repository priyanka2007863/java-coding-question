import java.util.Scanner;

public class DaysToYMD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total days: ");
        int days = sc.nextInt();
        int years = days / 365;
        int rem = days % 365;
        int months = rem / 30;
        int d = rem % 30;
        System.out.println(years + " years, " + months + " months, " + d + " days");
        sc.close();
    }
}
