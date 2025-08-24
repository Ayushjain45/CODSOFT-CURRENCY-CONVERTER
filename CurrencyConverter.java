import java.util.Scanner;

public class CurrencyConverter {

    // Exchange rates (as of 17/08/25)
    private static final double USD_TO_INR = 83.47;
    private static final double INR_TO_USD = 0.01198;
    private static final double EUR_TO_INR = 89.10;
    private static final double INR_TO_EUR = 0.0113;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        System.out.println("=== Unique Currency Converter ===");

        while (run) {
            System.out.println("\nChoose an option:");
            System.out.println("1. USD → INR");
            System.out.println("2. INR → USD");
            System.out.println("3. EUR → INR");
            System.out.println("4. INR → EUR");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            double amount, converted;

            switch (choice) {
                case 1:
                    System.out.print("Enter amount in USD: ");
                    amount = sc.nextDouble();
                    converted = amount * USD_TO_INR;
                    System.out.printf("Converted: %.2f USD = %.2f INR\n", amount, converted);
                    break;

                case 2:
                    System.out.print("Enter amount in INR: ");
                    amount = sc.nextDouble();
                    converted = amount * INR_TO_USD;
                    System.out.printf("Converted: %.2f INR = %.2f USD\n", amount, converted);
                    break;

                case 3:
                    System.out.print("Enter amount in EUR: ");
                    amount = sc.nextDouble();
                    converted = amount * EUR_TO_INR;
                    System.out.printf("Converted: %.2f EUR = %.2f INR\n", amount, converted);
                    break;

                case 4:
                    System.out.print("Enter amount in INR: ");
                    amount = sc.nextDouble();
                    converted = amount * INR_TO_EUR;
                    System.out.printf("Converted: %.2f INR = %.2f EUR\n", amount, converted);
                    break;

                case 5:
                    System.out.println("Thank you for using Currency Converter!");
                    run = false;
                    break;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }

        sc.close();
    }
}