import java.util.Scanner;

public class PalindromeCheckerApp {

    // Method to check palindrome
    public static boolean isPalindrome(String input) {
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // =============================
        // UC1 – Welcome Message Module
        // =============================
        System.out.println("=================================");
        System.out.println(" Welcome to Palindrome Checker ");
        System.out.println("=================================");

        // =============================
        // UC2 – Hardcoded Palindrome
        // =============================
        String hardcodedWord = "madam";
        System.out.println("\nChecking hardcoded word: " + hardcodedWord);

        if (isPalindrome(hardcodedWord)) {
            System.out.println("Result: It is a palindrome.");
        } else {
            System.out.println("Result: Not a palindrome.");
        }

        // =============================
        // UC3 – User Input Palindrome
        // =============================
        System.out.println("\nEnter a word to check:");
        String userInput = scanner.nextLine();

        if (isPalindrome(userInput)) {
            System.out.println("Result: It is a palindrome.");
        } else {
            System.out.println("Result: Not a palindrome.");
        }

        // =============================
        // UC4 – Multiple Inputs (Loop)
        // =============================
        String choice;
        do {
            System.out.println("\nEnter another word:");
            String word = scanner.nextLine();

            if (isPalindrome(word)) {
                System.out.println("Result: It is a palindrome.");
            } else {
                System.out.println("Result: Not a palindrome.");
            }

            System.out.println("Do you want to check another word? (yes/no)");
            choice = scanner.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        // =============================
        // UC5 – Exit Message
        // =============================
        System.out.println("\nThank you for using Palindrome Checker App!");
        scanner.close();
    }
}