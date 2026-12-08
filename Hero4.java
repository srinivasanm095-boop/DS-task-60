import java.util.Scanner;
public class Hero4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int left = n, right = 0, divisor = 1;
        if (n < 0) {
            System.out.println("Not Palindrome");
            return;
        }
        while (left / divisor >= 10) divisor *= 10;
        boolean palindrome = true;
        while (left > 0) {
            int first = left / divisor;
            int last = left % 10;
            if (first != last) {
                palindrome = false;
                break;
            }
            left = (left % divisor) / 10;
            divisor /= 100;
        }
        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }
}
