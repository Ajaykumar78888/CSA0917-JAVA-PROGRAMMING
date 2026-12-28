import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units.");
            sc.close();
            return;
        }

        // Challenge tariff: progressive slabs + fixed charge.
        double bill = 50.0;
        int remaining = units;

        int slab1 = Math.min(remaining, 100);
        bill += slab1 * 1.50;
        remaining -= slab1;

        int slab2 = Math.min(remaining, 100);
        bill += slab2 * 2.50;
        remaining -= slab2;

        int slab3 = Math.min(remaining, 100);
        bill += slab3 * 4.00;
        remaining -= slab3;

        bill += remaining * 6.00;

        System.out.printf("Electricity bill: Rs. %.2f%n", bill);
        sc.close();
    }
}