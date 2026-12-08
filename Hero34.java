import java.util.*;
public class Hero34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            set.add(a[i]);
        }
        int k = Math.abs(sc.nextInt());
        for (int x : a) {
            if ((long) x + k <= Integer.MAX_VALUE && set.contains(x + k) ||
                (long) x - k >= Integer.MIN_VALUE && set.contains(x - k)) {
                System.out.println("Pair Found");
                return;
            }
        }
        System.out.println("Pair Not Found");
    }
}
