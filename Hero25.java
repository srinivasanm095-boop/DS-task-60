import java.util.Scanner;
public class Hero25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++) {
            boolean exists = false;
            for (int j = 0; j < count; j++) if (result[j] == a[i]) exists = true;
            if (!exists) result[count++] = a[i];
        }
        for (int i = 0; i < count; i++) System.out.print(result[i] + " ");
    }
}
