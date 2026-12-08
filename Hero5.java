import java.util.Scanner;
public class Hero5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) sum += s.charAt(i) - '0';
        }
        System.out.println(sum);
    }
}
