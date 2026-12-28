import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Not an Armstrong Number");
            sc.close();
            return;
        }

        int original = number;
        int temp = number;
        int digits = 0;

        // Count the digits. Zero has one digit.
        do {
            digits++;
            temp /= 10;
        } while (temp != 0);

        temp = number;
        long sum = 0;

        // Add each digit raised to the number of digits.
        do {
            int digit = temp % 10;
            long power = 1;

            for (int i = 0; i < digits; i++) {
                power *= digit;
            }

            sum += power;
            temp /= 10;
        } while (temp != 0);

        if (sum == original) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is not an Armstrong Number");
        }

        sc.close();
    }
}
