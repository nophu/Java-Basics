import java.util.ArrayList;
import java.util.Collections;
public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        System.out.println("First element: " + numbers.get(0));
        numbers.remove(1);
        boolean containsTwenty = numbers.contains(20);
        System.out.println("Contains 20? " + containsTwenty);
        int size = numbers.size();
        System.out.println("Size of the list: " + size);
        Collections.sort(numbers);
        for (Integer num : numbers) {
            System.out.println("Number: " + num);
        }
    }
}

