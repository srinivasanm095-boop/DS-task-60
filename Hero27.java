import java.util.*;
public class Hero27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        HashSet<Integer> printed = new HashSet<>();
        for (int x : a)
            for (int y : b)
                if (x == y && printed.add(x)) System.out.print(x + " ");
    }
}
