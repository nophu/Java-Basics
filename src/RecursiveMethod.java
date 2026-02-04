public class RecursiveMethod {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        System.out.println(findSum(arr, arr.length - 1)); //subtracts one to not go out of bounds of the array
        System.out.println("");
    }

    static int findSum(int a[], int n) {
        if (n < 0) { //checks when the index finally hits zero, which means it has gone through all numbers
            return 0;
        }
        return a[n] + findSum(a, n - 1); //adds array indexed at certain integer, then recalls method with the subtraction of 1 to stay in bounds and index
    }
}
