public class recursiveTest3 {
    public static void main(String[] args) {
        printFun(3);
    }

    static void printFun(int n) {
        if (n < 1) {
            return;
        } else {
            System.out.printf("%d,", n);

            // statement 2
            printFun(n - 1);
            System.out.printf("%d,", n);
            return;
        }
    }
}
