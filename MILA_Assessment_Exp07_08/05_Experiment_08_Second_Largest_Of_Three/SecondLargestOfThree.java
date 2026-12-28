import java.util.Scanner;

public class SecondLargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int largest = Math.max(a, Math.max(b, c));
        int secondLargest = Math.max(
            Math.min(a, b),
            Math.max(Math.min(a, c), Math.min(b, c))
        );

        System.out.println("Second largest: " + secondLargest);
        sc.close();
    }
}