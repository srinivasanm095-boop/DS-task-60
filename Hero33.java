import java.util.Scanner;
public class Hero33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int k = sc.nextInt();
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (Math.abs((long) a[i] - a[j]) == Math.abs((long) k)) {
                    System.out.println("Pair Found");
                    return;
                }
        System.out.println("Pair Not Found");
    }
}
