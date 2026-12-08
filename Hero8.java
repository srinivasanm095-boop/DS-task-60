import java.util.Scanner;
public class Hero8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt()), max = 0;
        while (n > 0) {
            max = Math.max(max, n % 10);
            n /= 10;
        }
        System.out.println(max);
    }
}
