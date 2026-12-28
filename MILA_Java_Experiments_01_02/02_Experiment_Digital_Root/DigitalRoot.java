import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        number = Math.abs(number);

        while (number >= 10) {
            long sum = 0;

            while (number > 0) {
                sum += number % 10;
                number /= 10;
            }

            number = sum;
        }

        System.out.println("Digital root: " + number);

        sc.close();
    }
}
