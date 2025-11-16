import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

/**
 * Tip Calculator
 * Purpose: Prompt for bill, tip percent, and optional split, then display tip, total, and per-person total.
 * This program demonstrates: input validation, arithmetic, formatting, and clear program structure.
 */
public class TipCalculator {

    private static BigDecimal readPositiveDecimal(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String raw = in.nextLine().trim();
                BigDecimal val = new BigDecimal(raw);
                if (val.compareTo(BigDecimal.ZERO) > 0) {
                    return val;
                }
                System.out.println("Please enter a number greater than 0.");
            } catch (Exception ex) {
                System.out.println("Not a valid number. Try again.");
            }
        }
    }

    private static BigDecimal readNonNegativeDecimal(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String raw = in.nextLine().trim();
                BigDecimal val = new BigDecimal(raw);
                if (val.compareTo(BigDecimal.ZERO) >= 0) {
                    return val;
                }
                System.out.println("Please enter a number ≥ 0.");
            } catch (Exception ex) {
                System.out.println("Not a valid number. Try again.");
            }
        }
    }

    private static int readAtLeastOneInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String raw = in.nextLine().trim();
                int val = Integer.parseInt(raw);
                if (val >= 1) return val;
                System.out.println("Please enter an integer ≥ 1.");
            } catch (Exception ex) {
                System.out.println("Not a valid whole number. Try again.");
            }
        }
    }

    private static String money(BigDecimal amt) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
        return nf.format(amt);
    }

    public static void main(String[] args) {
        System.out.println("=== Tip Calculator ===");

        try (Scanner input = new Scanner(System.in)) {
            BigDecimal bill = readPositiveDecimal(input, "Enter bill amount: ");
            BigDecimal tipPercent = readNonNegativeDecimal(input, "Enter tip percent (e.g., 18 or 18.5): ");
            int split = readAtLeastOneInt(input, "Split the bill by how many people? (enter 1 for no split): ");

            BigDecimal tipAmount = bill
                    .multiply(tipPercent)
                    .divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);

            BigDecimal total = bill.add(tipAmount);
            BigDecimal perPerson = total.divide(new BigDecimal(split), 4, RoundingMode.HALF_UP);

            tipAmount = tipAmount.setScale(2, RoundingMode.HALF_UP);
            total = total.setScale(2, RoundingMode.HALF_UP);
            perPerson = perPerson.setScale(2, RoundingMode.HALF_UP);

            System.out.println("\n--- Receipt ---");
            System.out.println("Bill:        " + money(bill.setScale(2, RoundingMode.HALF_UP)));
            System.out.println("Tip (" + tipPercent.stripTrailingZeros().toPlainString() + "%): " + money(tipAmount));
            System.out.println("Total:       " + money(total));
            if (split > 1) {
                System.out.println("Per Person (" + split + "): " + money(perPerson));
            }
            System.out.println("Thank you!");
        }
    }
}
