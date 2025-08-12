import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Static exchange rates (Base currency: USD)
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("EUR", 0.92);
        rates.put("INR", 83.12);
        rates.put("GBP", 0.78);
        rates.put("JPY", 145.54);

        System.out.println("=== Currency Converter ===");
        System.out.println("Available Currencies: " + rates.keySet());

        // Get base currency
        String base;
        while (true) {
            System.out.print("Enter base currency (e.g., USD): ");
            base = sc.nextLine().toUpperCase();
            if (rates.containsKey(base)) break;
            System.out.println("Invalid currency. Try again.");
        }

        // Get target currency
        String target;
        while (true) {
            System.out.print("Enter target currency (e.g., INR): ");
            target = sc.nextLine().toUpperCase();
            if (rates.containsKey(target)) break;
            System.out.println("Invalid currency. Try again.");
        }

        // Get amount
        double amount = 0;
        while (true) {
            System.out.print("Enter amount in " + base + ": ");
            String amtStr = sc.nextLine();
            try {
                amount = Double.parseDouble(amtStr);
                if (amount < 0) {
                    System.out.println("Amount cannot be negative.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Try again.");
            }
        }

        // Conversion
        double amountInUSD = amount / rates.get(base);
        double convertedAmount = amountInUSD * rates.get(target);

        System.out.printf("%.2f %s = %.2f %s%n", amount, base, convertedAmount, target);

        sc.close();
    }
}

