//class activity one
// seeing if its customer number format(LLLNNN)

import java.util.Scanner;

public class CharacterClassChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("Enter a Customer Number: ");
        input = scanner.next();
        isValid(input);
        scanner.close();
    }

    static boolean isValid(String string) {
        String sub = string.substring(0, 3);
        String subF = string.substring(4, 6);
        char c;
        char cF;

        for (int i = 0; i < sub.length(); i++) {
            c = sub.charAt(i);
            if (Character.isLetter(c)) {
            } else {
                System.out.println("Invalid Customer Input");
                return false;
            } // end of starting if statement
        } // end of first for loop

        for (int j = 0; j < subF.length(); j++) {
            cF = subF.charAt(j);
            if (Character.isDigit(cF)) {
            } else {
                System.out.println("Invalid Customer Input");
                return false;
            } // end of last if statement
        } // end of second for loop

        System.out.println("Valid Customer input");
        return true;
    }// end of isValid Method
}
