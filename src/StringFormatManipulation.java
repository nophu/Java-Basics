import java.util.Scanner;

public class StringFormatManipulation {

    // format: (xxx)xxx-xxx
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a valid Phone Number:");
        String input = scanner.next();
        scanner.close();
        StringBuilder str = new StringBuilder("");
        str.append(input);
        String tmp = str.toString();
        if (isValid(tmp) == false) {
            System.out.println("The phone number is formatted, changing to unformatted...");
            System.out.println("Phone number unformatted is:\t" + unformat(tmp));
        } else if (isValid(tmp) == true) {
            System.out.println("The phone number is unformatted, changing to formatted...");
            System.out.println("Phone number formatted is:\t" + format(tmp));
        }
    }

    static boolean isValid(String str) {
        char c;
        for (int i = 0; i < str.length(); i++) {
            c = str.charAt(i);
            if (Character.isDigit(c)) {
            } else {
                return false;
            }
        }
        return true;
    }

    // unformats phone number string
    static String unformat(String str) { // (xxx)xxx-xxxx - xxxxxxxxxx
        StringBuilder s = new StringBuilder("");

        String uno = "";
        String dos = "";
        String tres = "";

        str = str.replaceAll("\\(", "");
        str = str.replaceAll("\\)", "");
        str = str.replaceAll("-", "");

        uno = str.substring(0, 3);
        dos = str.substring(3, 6);
        tres = str.substring(6);

        s.append(uno).append(dos).append(tres);
        return s.toString();
    }

    static String format(String str) { // xxxxxxxxxx - (xxx)xxx-xxxx
        StringBuilder s = new StringBuilder("");

        String uno = "";
        String dos = "";
        String tres = "";

        uno = str.substring(0, 3);
        dos = str.substring(3, 6);
        tres = str.substring(6);

        s.append("(").append(uno).append(")").append(dos).append("-").append(tres);
        return s.toString();
    }
}