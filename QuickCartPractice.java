import java.util.Scanner;

// This program simulates a simple shopping system that calculates the subtotal of two items,
// applies a discount if applicable, checks for freebie eligibility, and displays a thank you message.
public class QuickCartPractice {

    // Method 1: Displays a greeting message to the user by printing welcome text to the console. This method does not return any value.
    public static void displayGreeting() {
        System.out.println("Welcome to QuickCart!");
        System.out.println("Let's compute your total for today’s purchase.\n");
    }

    // Method 2: Computes and returns the subtotal by adding the prices of two items provided as parameters.
    // This method accepts two item prices and returns their sum.
    public static double computeSubtotal(double price1, double price2) {
        double subtotal = price1 + price2;
        return subtotal; // sends subtotal value back to main()
    }

    // Method 3: Calculates and applies a 15% discount if the subtotal is greater than or equal to ₱1000; otherwise, no discount is applied and the original subtotal is returned.
    // Otherwise, returns the same subtotal.
    public static double applyDiscount(double subtotal) {
        double discount = 0;
        if (subtotal >= 1000) {
            discount = subtotal * 0.15; // 15% discount
            System.out.println("Discount applied: ₱" + String.format("%.2f", discount));
        } else {
            System.out.println("No discount applied.");
        }
        return subtotal - discount; // return the new total
    }

    // Main method to execute the program
    public static void main(String[] args) {

        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);

        // Step 1: Call the greeting method
        displayGreeting();

        // Step 2: Ask for input prices
        System.out.print("Enter price of first item: ");
        double price1 = sc.nextDouble();

        System.out.print("Enter price of second item: ");
        double price2 = sc.nextDouble();

        // Step 3: Compute subtotal by calling the computeSubtotal() method
        double subtotal = computeSubtotal(price1, price2);
        System.out.println("Subtotal: ₱" + String.format("%.2f", subtotal));

        // Step 4: Apply discount using the applyDiscount() method
        double total = applyDiscount(subtotal);
        System.out.println("Total amount due: ₱" + String.format("%.2f", total));

        // Step 5: Check for free gift eligibility
        checkFreebie(total);

        // Step 6: Display thank you message
        displayThankYou();

        // Close Scanner object
        sc.close();
    }

    // Method 4: Displays a thank you message to the user after checkout by printing a message to the console.
    public static void displayThankYou() {
        System.out.println("\nThank you for shopping with QuickCart! Have a great day!");
    }

    // Method 5: Checks if the total amount qualifies for a free gift by evaluating if it is at least ₱2000 and prints the corresponding message.
    public static void checkFreebie(double total) {
        if (total >= 2000) {
            System.out.println("Congratulations! You have earned a free gift!");
        } else {
            System.out.println("Spend ₱1500 or more to earn a free gift.");
        }
    }
}