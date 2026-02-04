import java.util.Random;

public class ternayOperators {
    public static void main(String[] args) {
        Random r = new Random();
        int num = r.nextInt(12);
        String msg = num > 10
                ? "Number is greater than 10"
                : "Number is less than or equal to 10";
        System.out.println(msg);
    }
}