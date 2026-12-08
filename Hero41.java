import java.util.Scanner;
public class Hero41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine(), b = sc.nextLine();
        boolean result = a.length() == b.length();
        for (int i = 0; i < a.length() && result; i++) {
            int countA = 0, countB = 0;
            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(i) == a.charAt(j)) countA++;
                if (a.charAt(i) == b.charAt(j)) countB++;
            }
            if (countA != countB) result = false;
        }
        System.out.println(result ? "Anagrams" : "Not Anagrams");
    }
}
