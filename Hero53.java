import java.util.Scanner;
public class Hero53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = Math.abs(sc.nextInt()), b = Math.abs(sc.nextInt());
        if (a == 0 || b == 0) {
            System.out.println(0);
            return;
        }
        long value = Math.max(a, b);
        while (value % a != 0 || value % b != 0) value += Math.max(a, b);
        System.out.println(value);
    }
}
