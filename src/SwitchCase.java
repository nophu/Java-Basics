import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        String[] arr = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "K", "Q" };
        String tmp = "";
        int i = -1;
        for (String str : arr) {
            tmp += str += "\t";
            i++;
        }
        System.out.println(i);
        System.out.println(tmp);

        System.out.println("Enter an element in the array list to find an index:\t");
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine().toUpperCase();

        System.out.println(valueOf(input));
        System.out.println(valueOfEX(input));

    }

    // saves time on each number case, on switch case
    static int valueOf(String str) {
        int i = 0;
        switch (str) {
            case "A":
                i += 11;
                break;
            case "2":
            case "3":
            case "4":
            case "5":
            case "6":
            case "7":
            case "8":
            case "9":
            case "10":
                i += Integer.parseInt(str);
                break;
            case "J":
                i += 10;
                break;
            case "K":
                i += 10;
                break;
            case "Q":
                i += 10;
                break;
            default:
                i += 0;
                break;
        }
        return i;
    }

    // standard and normal switch case
    static int valueOfEX(String str) {
        int i = 0;
        switch (str) {
            case "A":
                i += 11;
                break;
            case "2":
                i += 2;
                break;
            case "3":
                i += 3;
                break;
            case "4":
                i += 4;
                break;
            case "5":
                i += 5;
                break;
            case "6":
                i += 6;
                break;
            case "7":
                i += 7;
                break;
            case "8":
                i += 8;
                break;
            case "9":
                i += 9;
                break;
            case "10":
                i += 10;
                break;
            case "J":
                i += 10;
                break;
            case "K":
                i += 10;
                break;
            case "Q":
                i += 10;
                break;
            default:
                i += 0;
                break;
        }
        return i;
    }
}
