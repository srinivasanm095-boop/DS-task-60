import java.util.Scanner;
public class Hero19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int query = sc.nextInt(), count = 0;
        for (int x : a) if (x == query) count++;
        System.out.println(count);
    }
}
