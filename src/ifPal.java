import java.util.Scanner;

public class ifPal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(isPalindrome(input));
    }

    static boolean isPalindrome(String s) {
        boolean pal = false;
        char c;
        StringBuilder str = new StringBuilder(s);
        String yer = str.reverse().toString();
            if(str.toString() = yer) { 
                return true;
            }

        if (s.length() == 0 || s.length() == 1) {
            return true;
        }
        if (s.charAt(0) == s.charAt(s.length() - 1)) {
            return isPalindrome(s.substring(1, s.length() - 1));
        }
        return false;
    }

}
