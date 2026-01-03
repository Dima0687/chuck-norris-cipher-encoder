package de.eisner;

import java.util.function.Function;

/**
 * Provides functionality to encode plain text into a custom unary-based binary format.
 * Each character is converted to a 7-bit binary sequence, which is then transformed
 * into sequences of zeros.
 */
public class Encoder {

    /**
     * Iterates through the input string and applies a transformation function to each character.
     * @param input The text to transform.
     * @param fn    The function mapping characters to their string representation.
     * @return The combined transformed string.
     */
    private static String transformInput(String input, Function<Character, String> fn) {
        char[] chars = input.toCharArray();
        StringBuilder b = new StringBuilder();
        if (input.isEmpty()) return b.toString();

        for (int i = 0; ; i++) {
            char ch = chars[i];
            String result = fn.apply(ch);
            b.append(result);
            if (i == chars.length - 1)
                return b.toString();
        }
    }

    /**
     * Converts a character code into a 7-bit binary string representation.
     * @param ch The integer value of the character.
     * @return A string representing the 7-bit binary value.
     */
    private static String transformIntoBinary(int ch) {
        return String.format("%07d", Integer.parseInt(Integer.toBinaryString(ch)));
    }

    /**
     * Encodes a plain text string into the custom format.
     * Conversion logic:
     * - '1' is represented by "0 " followed by a sequence of '0's for the count.
     * - '0' is represented by "00 " followed by a sequence of '0's for the count.
     * @param input The plain text to encode.
     * @return The encoded string consisting of sequences of zeros.
     */
    public static String encode(String input) {
        String binaryString = transformInput(input, Encoder::transformIntoBinary);

        StringBuilder reversedBinaryString = new StringBuilder(binaryString).reverse();
        StringBuilder sb = new StringBuilder();
        int length = reversedBinaryString.length();
        int count = 0;
        int actualNum = -1;


        while (!reversedBinaryString.isEmpty()) {
            int n = Integer.parseInt(reversedBinaryString.substring(length - 1, length));
            reversedBinaryString.deleteCharAt(--length);

            if (actualNum != n) {
                actualNum = n;

                if (count > 0) {
                    sb
                            .append("0".repeat(count))
                            .append(" ");
                    count = 0;
                }

                sb
                        .append(n == 0 ? "00" : "0")
                        .append(" ");
                count++;
            } else {
                count++;
            }
        }
        if (count > 0) {
            sb.append("0".repeat(count));
        }
        return sb.toString();
    }
}
