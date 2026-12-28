public class OperatorsPredictOutput {
    public static void main(String[] args) {
        System.out.println("1) " + (10 + 5 * 2));
        System.out.println("2) " + ((10 + 5) * 2));
        System.out.println("3) " + (17 / 5));
        System.out.println("4) " + (17 % 5));
        System.out.println("5) " + (5 / 2.0));
        System.out.println("6) " + (int) 7.9);
        System.out.println("7) " + (int) (7.9 + 2.8));
        System.out.println("8) " + (5 + 2 + "Java"));
        System.out.println("9) " + ("Java" + 5 + 2));
        int x = 5;
        System.out.println("10) " + (x++ + ++x));
    }
}