import java.util.Scanner;
public class Hero45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int count = 0;
        String vowels = "aeiou";
        for (int i = 0; i < s.length(); i++)
            for (int j = 0; j < vowels.length(); j++)
                if (s.charAt(i) == vowels.charAt(j)) count++;
        System.out.println(count);
    }
}
