import java.util.*;
public class Hero32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> seen = new HashSet<>();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int target = sc.nextInt();
        for (int x : a) {
            if (seen.contains(target - x)) {
                System.out.println((target - x) + " " + x);
                return;
            }
            seen.add(x);
        }
        System.out.println("Pair not found");
    }
}
