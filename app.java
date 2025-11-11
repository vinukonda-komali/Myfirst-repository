Here’s a simple, complete, and runnable Java program that takes user input and prints a greeting.
It includes input validation and handles edge cases like empty input.
Javaimport java.util.Scanner;

public class SimpleGreeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim(); // Remove leading/trailing spaces

        // Validate input
        if (name.isEmpty()) {
            System.out.println("You didn't enter a name. Please run the program again.");
        } else {
            System.out.println("Hello, " + name + "! Welcome to Java programming.");
        }

        scanner.close();
    }
}

How it works:

Imports Scanner to read user input.
Trims spaces so "  John  " becomes "John".
Checks for empty input to avoid printing a blank name.
Prints a friendly greeting.

Example Run:
Enter your name: Alice
Hello, Alice! Welcome to Java programming.

If you want, I can also give you a slightly more advanced Java example like a calculator or number guessing game.
Do you want me to prepare that next?

