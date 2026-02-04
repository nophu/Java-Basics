public class IterateArray {
    public static void main(String[] args) {
        String[] arr = { "A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "K", "Q" };
        int len = arr.length;
        String s;
        // regular for loop
        for (int i = 0; i < arr.length; i++) {
            s = arr[i];
            System.out.println(s);
        }
        // enhanced for loop
        for (String str : arr) {
            s = str;
            System.out.println(s);
        }

    }
}
