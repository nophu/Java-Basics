public class fun4 {
    public static void main(String[] args) {
        fun4(4);
    }

    static void fun4(int x) {
        if (x > 0) {
            fun4(--x);
            System.out.println(x);
            fun4(--x);
        }
    }
}
// 3,1,0