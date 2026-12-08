import java.util.Scanner;
public class Hero15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n - 1];
        for (int i = 0; i < n - 1; i++) a[i] = sc.nextInt();
        for (int x = 1; x <= n; x++) {
            boolean found = false;
            for (int value : a) if (value == x) found = true;
            if (!found) {
                System.out.println(x);
                break;
            }
        }
    }
}
