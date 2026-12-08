import java.util.Scanner;
public class Hero40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        long total = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            total += a[i];
        }
        long left = 0;
        for (int i = 0; i < n; i++) {
            total -= a[i];
            if (left == total) {
                System.out.println(i);
                return;
            }
            left += a[i];
        }
        System.out.println("No equilibrium index");
    }
}
