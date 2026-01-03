package de.eisner;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Provides functionality to decode a custom unary-based binary format back into plain text.
 * The decoding process interprets blocks of zeros as bit values and their counts.
 */
public class Decoder {

    /**
     * Splits the encoded string into chunks and reconstructs the full binary string.
     * @param encoded The string encoded in the custom zero-sequence format.
     * @return A concatenated string of bits (0s and 1s).
     */
    private static String transformIntoConcatenatedBinary(String encoded) {
        List<String> list = List.of(encoded.split("\\s+"));
        int chunkSize = 2;

        List<List<String>> chunks = IntStream.range(0, (list.size() + chunkSize - 1) / chunkSize)
                .mapToObj(i -> list.subList(i * chunkSize, Math.min((i + 1) * chunkSize, list.size())))
                .toList();

        StringBuilder binary = getBinary(chunks);
        return binary.toString();
    }

    /**
     * Processes pairs of chunks to build a binary representation.
     * The first chunk in a pair defines the bit type (0 or 00),
     * and the second chunk defines the frequency.
     * @param chunks A list of string pairs representing bit type and count.
     * @return A StringBuilder containing the reconstructed binary string.
     * @throws IllegalArgumentException If the format is invalid or the bit length is not a multiple of 7.
     */
    private static StringBuilder getBinary(List<List<String>> chunks) throws IllegalArgumentException {
        StringBuilder binary = new StringBuilder();
        String errMsg = "Encoded string is not valid.";
        int max = 0;
        int multiple = 7;

        for (var chunk : chunks) {
            String number;
            if (chunk.getFirst().equals("0")) {
                number = "1";
            } else if (chunk.getFirst().equals("00")) {
                number = "0";
            } else {
                throw new IllegalArgumentException(errMsg);
            }

            int appearance = chunk.getLast().length();
            max += appearance;
            binary.append(number.repeat(appearance));
        }

        if (max % multiple != 0) {
            throw new IllegalArgumentException(errMsg);
        }

        return binary;
    }

    /**
     * Splits a long binary string into 7-bit blocks.
     * @param concatenatedBinary The full binary string.
     * @return An array of 7-bit binary strings.
     */
    private static String[] transformIntoBinaryParts(String concatenatedBinary) {
        int splitAfterN = 7; // 7 bits
        return concatenatedBinary.split("(?<=\\G.{" + splitAfterN + "})");
    }

    /**
     * Decodes a custom encoded string back into the original text.
     * @param encodedString The string to decode.
     * @return The decoded plain text.
     * @throws IllegalArgumentException If the input format is invalid.
     */
    public static String decode(String encodedString) {
        String concatenatedBinaryString = transformIntoConcatenatedBinary(encodedString);
        String[] binaryParts = transformIntoBinaryParts(concatenatedBinaryString);
        StringBuilder decodedText = new StringBuilder();

        for (String binary : binaryParts) {
            decodedText
                    .append((char) Integer
                            .parseInt(binary, 2));
        }

        return decodedText.toString();
    }
}
