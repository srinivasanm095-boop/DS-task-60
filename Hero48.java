import java.util.Scanner;
public class Hero48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean[] seen = new boolean[65536];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!seen[c]) {
                result.append(c);
                seen[c] = true;
            }
        }
        System.out.println(result);
    }
}
