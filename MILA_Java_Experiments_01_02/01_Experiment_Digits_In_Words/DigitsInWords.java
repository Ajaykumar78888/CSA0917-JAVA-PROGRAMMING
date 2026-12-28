import java.util.Scanner;

public class DigitsInWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = sc.nextLine().trim();

        String[] words = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        if (number.isEmpty()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int start = 0;
        if (number.charAt(0) == '-') {
            System.out.print("Minus ");
            start = 1;
        }

        if (start == number.length()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        boolean valid = true;
        for (int i = start; i < number.length(); i++) {
            if (!Character.isDigit(number.charAt(i))) {
                valid = false;
                break;
            }
        }

        if (!valid) {
            System.out.println("Invalid input");
        } else {
            for (int i = start; i < number.length(); i++) {
                int digit = number.charAt(i) - '0';
                System.out.print(words[digit]);
                if (i < number.length() - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
