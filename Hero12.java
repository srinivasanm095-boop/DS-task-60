import java.util.*;
public class Hero12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (!set.add(x)) found = true;
        }
        System.out.println(found ? "Contains Duplicates" : "No Duplicates");
    }
}
