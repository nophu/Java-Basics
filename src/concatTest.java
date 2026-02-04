import java.util.Scanner;

public class concatTest {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your firstname: ");
        String first = scanner.nextLine().toUpperCase();
        System.out.println("\t");

        System.out.println("Enter your lastname: ");
        String last = scanner.nextLine().toUpperCase();
        System.out.println("\t");

        System.out.println(first.concat(" " + last));
    }
}