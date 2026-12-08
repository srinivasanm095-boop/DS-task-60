import java.util.Scanner;
public class Hero7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] digits = new int[s.length()];
        int count = 0, max = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) digits[count++] = s.charAt(i) - '0';
        }
        for (int i = 0; i < count; i++) if (digits[i] > max) max = digits[i];
        System.out.println(max);
    }
}
