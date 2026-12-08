import java.util.*;
public class Hero18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            frequency.put(a[i], frequency.getOrDefault(a[i], 0) + 1);
        }
        for (int x : a) if (frequency.get(x) > 1) {
            System.out.println(x);
            return;
        }
        System.out.println("No repeating element");
    }
}
