import java.util.Scanner;
public class Hero26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n == 0) return;
        int index = 1;
        for (int i = 1; i < n; i++)
            if (a[i] != a[index - 1]) a[index++] = a[i];
        for (int i = 0; i < index; i++) System.out.print(a[i] + " ");
    }
}
