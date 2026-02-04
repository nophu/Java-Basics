import java.util.Scanner;

public class SplitArrayIndividual {
    public static void main(String[] args) {
        String[] arr = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "K", "Q" };
        String tmp = "";

        // iterates through array using enhanced for loop
        String s = "";
        for (String str : arr) {
            s += str += " "; // adds space & adds empty string s to disected string array str
        }
        System.out.println(s);

        // iterates through array using enhanced for loop
        String st = "";
        for (String str : arr) {
            st += str; // no space & adds empty string st to disected String array str
        }
        System.out.println(st);

        // finds index of each element and prints it
        System.out.println("Enter an index of an element from the displayed array:\t");
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();

        int integer = Integer.parseInt(input);
        System.out.println(tmp += arr[integer]);

    }
}
