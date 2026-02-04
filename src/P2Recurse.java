public class P2Recurse {
    public static void main(String[] args) {
        System.out.println(fun1(4));
    }

    static int fun1(int n) {
        if (n == 1) {
            return 0;
        } else {
            return 1 + fun1(n / 2);
        }
    }
}

// It returns how many times 2 can go into n.

// Example with n = 4;
// fun1(4) -> returns 1 + fun(2) = 2
// fun1(2) -> returns 1 + fun(1) = 1
// fun1(1) -> returns 0
