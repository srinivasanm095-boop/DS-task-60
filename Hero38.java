import java.util.Scanner;
public class Hero38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long current = 0, max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            current = Math.max(x, current + x);
            max = Math.max(max, current);
        }
        System.out.println(max);
    }
}
