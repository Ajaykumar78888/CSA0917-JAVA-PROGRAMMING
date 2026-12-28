import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;

        System.out.print("Enter marks for 5 subjects (0-100): ");
        for (int i = 1; i <= 5; i++) {
            double mark = sc.nextDouble();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid marks. Enter values from 0 to 100.");
                sc.close();
                return;
            }
            total += mark;
        }

        double average = total / 5.0;
        String grade;
        if (average >= 90) grade = "A+";
        else if (average >= 80) grade = "A";
        else if (average >= 70) grade = "B";
        else if (average >= 60) grade = "C";
        else if (average >= 50) grade = "D";
        else grade = "F";

        System.out.printf("Average: %.2f%nGrade: %s%n", average, grade);
        sc.close();
    }
}