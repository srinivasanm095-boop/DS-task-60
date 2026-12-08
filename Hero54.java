import java.util.Scanner;
public class Hero54 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = Math.abs((long) sc.nextInt()), b = Math.abs((long) sc.nextInt());
        long x = a, y = b;
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        System.out.println(a == 0 || b == 0 ? 0 : (a / x) * b);
    }
}
