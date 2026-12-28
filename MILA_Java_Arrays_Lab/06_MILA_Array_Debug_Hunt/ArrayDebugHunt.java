public class ArrayDebugHunt {
    public static void main(String[] args) {
        // Bug fixes: use i < numbers.length, initialise the array,
        // and use the correct array length in the loop.
        int[] numbers = {10, 20, 30, 40};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        int[] scores = new int[3];
        scores[0] = 75;
        scores[1] = 80;
        scores[2] = 95;

        System.out.println("Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
    }
}
