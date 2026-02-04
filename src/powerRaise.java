import java.util.Scanner;

public class powerRaise {
    public static void main(String[] args) {
        System.out.println(power(2, 3));
        Scanner scan = new Scanner(System.in);
        StringBuilder str = new StringBuilder(scan.nextLine());
        System.out.println(str.reverse());
    }

    static int power(int base, int power) {
        if (power == 0) {
            return 1;
        } else {
            return base * power(base, power - 1);
        }
    }
}
