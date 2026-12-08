import java.util.Scanner;
public class Hero10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), temp = Math.abs(n), digits = 0, sum = 0;
        int x = temp;
        do {
            digits++;
            x /= 10;
        } while (x > 0);
        x = temp;
        do {
            int d = x % 10, power = 1;
            for (int i = 0; i < digits; i++) power *= d;
            sum += power;
            x /= 10;
        } while (x > 0);
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
    }
}
