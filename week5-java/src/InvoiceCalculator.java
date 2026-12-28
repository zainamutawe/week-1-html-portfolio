import java.util.Locale;
import java.util.Scanner;

public class InvoiceCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Item name: ");
        String itemName = input.nextLine();

        System.out.print("Unit price (JOD): ");
        double unitPrice = input.nextDouble();

        System.out.print("Quantity: ");
        int quantity = input.nextInt();

        System.out.print("Discount %: ");
        double discountRate = input.nextDouble();

        System.out.print("Tax %: ");
        double taxRate = input.nextDouble();

        double subtotal = unitPrice * quantity;
        double discount = subtotal * discountRate / 100;
        double tax = (subtotal - discount) * taxRate / 100;
        double total = subtotal - discount + tax;

        System.out.println("\n------ INVOICE ------");
        System.out.println("Item: " + itemName);
        System.out.printf("Subtotal: %.2f JOD%n", subtotal);
        System.out.printf("Discount: %.2f JOD%n", discount);
        System.out.printf("Tax:      %.2f JOD%n", tax);
        System.out.printf("Total:    %.2f JOD%n", total);

        input.close();
    }
}