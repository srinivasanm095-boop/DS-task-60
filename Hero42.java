import java.util.Scanner;
public class Hero42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine(), b = sc.nextLine();
        if (a.length() != b.length()) {
            System.out.println("Not Anagrams");
            return;
        }
        int[] count = new int[65536];
        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i)]++;
            count[b.charAt(i)]--;
        }
        for (int x : count) if (x != 0) {
            System.out.println("Not Anagrams");
            return;
        }
        System.out.println("Anagrams");
    }
}
