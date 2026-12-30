# Day 22 – Types and Operators

## What I Learned
- Used `String` to store text, `int` for whole numbers and `double` for decimal numbers.
- Used arithmetic operators (`*`, `/`, `-`, `+`) to calculate an invoice.
- Read user input from the console with `Scanner`.
- Formatted numbers to two decimal places with `System.out.printf()`.
- Used `Locale.US` so decimal numbers use a dot.

## Code Used
```java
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
```

## Program Output
```
Item name: Notebook
Unit price (JOD): 2.5
Quantity: 4
Discount %: 10
Tax %: 16

------ INVOICE ------
Item: Notebook
Subtotal: 10.00 JOD
Discount: 1.00 JOD
Tax:      1.44 JOD
Total:    10.44 JOD
```

## Testing
- Test 1: Notebook (price 2.5, quantity 4, discount 10%, tax 16%) gave a total of 10.44 JOD.
- Test 2: Mouse (price 12.75, quantity 2, discount 0%, tax 16%) gave a total of 29.58 JOD.
- Result: Process finished with exit code 0.