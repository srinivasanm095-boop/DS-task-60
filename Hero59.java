import java.util.Scanner;
public class Hero59 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Not a Power of 2");
            return;
        }
        while (n % 2 == 0) n /= 2;
        System.out.println(n == 1 ? "Power of 2" : "Not a Power of 2");
    }
}
