import java.io.DataOutputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class FileCompressor {

    public void compress(String inputPath, String outputPath)
            throws IOException {

        // Step 1: Read input file
        String text = Files.readString(
                Path.of(inputPath),
                StandardCharsets.UTF_8);

        // Step 2: Calculate character frequencies
        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(
                    ch,
                    frequencyMap.getOrDefault(ch, 0) + 1);
        }

        // Step 3: Build Huffman Tree
        HuffmanTree tree = new HuffmanTree();
        HuffmanNode root = tree.buildTree(text);

        // Step 4: Generate Huffman Codes
        HashMap<Character, String> codes = tree.generateCodes(root);

        // Step 5: Encode text
        HuffmanEncoder encoder = new HuffmanEncoder();
        String encodedText = encoder.encode(text, codes);

        // Step 6: Convert binary string into bytes
        int bitLength = encodedText.length();

        byte[] compressedBytes = new byte[(bitLength + 7) / 8];

        for (int i = 0; i < bitLength; i++) {

            if (encodedText.charAt(i) == '1') {

                compressedBytes[i / 8] |= (byte) (1 << (7 - (i % 8)));
            }
        }

        // Step 7: Write compressed data
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(
                        Files.newOutputStream(Path.of(outputPath))))) {

            // File signature
            dos.writeInt(0x48465546);

            // Original character count
            dos.writeInt(text.length());

            // Number of unique characters
            dos.writeInt(frequencyMap.size());

            // Store character frequencies
            for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {

                dos.writeChar(entry.getKey());
                dos.writeInt(entry.getValue());
            }

            // Store encoded bit length
            dos.writeInt(bitLength);

            // Store compressed bytes
            dos.write(compressedBytes);
        }

        System.out.println("\nFile compressed successfully!");
        System.out.println("Output: " + outputPath);
        System.out.println("Original characters: " + text.length());
        System.out.println("Encoded bits: " + bitLength);

        // Calculate file sizes in bytes.
        long originalSize = Files.size(Path.of(inputPath));
        long compressedSize = Files.size(Path.of(outputPath));

        // Calculate space saved.
        long spaceSaved = originalSize - compressedSize;

        // Calculate compression ratio safely.
        double compressionRatio = originalSize == 0
                ? 0
                : (double) originalSize / compressedSize;

        // Calculate space saved percentage safely.
        double spaceSavedPercentage = originalSize == 0
                ? 0
                : ((double) spaceSaved / originalSize) * 100;

        System.out.println("\n========== COMPRESSION STATISTICS ==========");

        System.out.println("Original Size: " + originalSize + " bytes");

        System.out.println("Compressed Size: " + compressedSize + " bytes");

        System.out.println("Space Saved: " + spaceSaved + " bytes");

        System.out.printf("Compression Ratio: %.2f:1%n", compressionRatio);

        System.out.printf("Space Saved Percentage: %.2f%%%n",
                spaceSavedPercentage);
    }
}
