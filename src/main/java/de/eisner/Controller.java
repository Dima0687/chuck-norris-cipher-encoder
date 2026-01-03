package de.eisner;

import java.util.Scanner;

/**
 * The entry point of the application.
 * Provides a command-line interface to interact with the Encoder and Decoder.
 */
public class Controller {
    /**
     * Main loop that handles user input and dispatches operations (encode, decode, exit).
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String operation = scanner.nextLine();

            try {
                switch (operation.toLowerCase()){
                    case "exit" -> {
                        printExitText();
                        scanner.close();
                        running = false;
                    }
                    case "encode" -> {
                        prompt();
                        String input = scanner.nextLine().trim();
                        printResult(Encoder.encode(input));
                    }
                    case "decode" -> {
                        boolean decode = true;
                        prompt(decode);
                        String input = scanner.nextLine().trim();
                        printResult(Decoder.decode(input), decode);
                    }
                    default -> System.out.printf("""
                        There is no '%s' operation
                        
                        """, operation);
                }
            } catch (IllegalArgumentException iae) {
                System.out.println(iae.getMessage() + "\n");
            }
        }
    }

    /**
     * Prints the main operation menu to the console.
     */
    private static void printMenu() {
        System.out.println("Please input operation (encode/decode/exit):");
    }

    /**
     * Prints a farewell message when the program terminates.
     */
    private static void printExitText() {
        System.out.println("Bye!");
    }

    /**
     * Prompts the user for a standard string input.
     */
    private static void prompt() {
        boolean decode = false;
        prompt(decode);
    }

    /**
     * Prompts the user for input, specifying whether it should be an encoded string or a plain string.
     * @param decode If true, prompts for an "encoded string"; otherwise prompts for a "string".
     */
    private static void prompt(boolean decode) {
        String label = decode ? "encoded string" : "string";
        System.out.printf("Input %s:%n", label);
    }

    /**
     * Prints the result of an encoding operation.
     * @param result The resulting string.
     */
    private static void printResult(String result) {
        boolean decoded = false;
        printResult(result, decoded);
    }

    /**
     * Prints the result of an operation with a label indicating if it was encoded or decoded.
     * @param result The processed string
     * @param decoded If true, labels the output as "Decoded"; otherwise as "Encoded".
     */
    private static void printResult(String result, boolean decoded) {
        System.out.printf("""
                %s string:
                %s
                
                """,
                decoded ? "Decoded" : "Encoded",
                result
                );
    }
}