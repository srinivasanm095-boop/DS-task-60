import java.util.Scanner;
public class Hero23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < n; i++) result[i] = a[n - 1 - i];
        for (int x : result) System.out.print(x + " ");
    }
}
