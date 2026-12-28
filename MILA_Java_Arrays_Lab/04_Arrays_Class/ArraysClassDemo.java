import java.util.Arrays;

public class ArraysClassDemo {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 8, 1, 3};

        Arrays.sort(numbers);
        System.out.println("Sorted: " + Arrays.toString(numbers));

        int index = Arrays.binarySearch(numbers, 3);
        System.out.println("Index of 3: " + index);

        int[] copy = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied: " + Arrays.toString(copy));
    }
}
