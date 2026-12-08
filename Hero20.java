import java.util.*;
public class Hero20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            frequency.put(x, frequency.getOrDefault(x, 0) + 1);
        }
        int queries = sc.nextInt();
        while (queries-- > 0) {
            int x = sc.nextInt();
            System.out.println(frequency.getOrDefault(x, 0));
        }
    }
}
