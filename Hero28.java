import java.util.*;
public class Hero28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> first = new HashSet<>();
        for (int i = 0; i < n; i++) first.add(sc.nextInt());
        int m = sc.nextInt();
        HashSet<Integer> printed = new HashSet<>();
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            if (first.contains(x) && printed.add(x)) System.out.print(x + " ");
        }
    }
}
