import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class FileDecompressor {

    public void decompress(String inputPath, String outputPath)
            throws IOException {

        // Read the compressed file.
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(
                        Files.newInputStream(Path.of(inputPath))))) {

            // Step 1: Verify the file signature.
            int signature = dis.readInt();

            if (signature != 0x48465546) {
                throw new IOException("Invalid compressed file!");
            }

            // Step 2: Read original character count.
            int originalLength = dis.readInt();

            // Step 3: Read character frequencies.
            int uniqueCharacters = dis.readInt();

            if (originalLength < 0 || uniqueCharacters < 0
                    || uniqueCharacters > originalLength) {
                throw new IOException("Invalid file metadata!");
            }

            HashMap<Character, Integer> frequencyMap = new HashMap<>();

            for (int i = 0; i < uniqueCharacters; i++) {

                char character = dis.readChar();
                int frequency = dis.readInt();

                if (frequency <= 0 ||
                        frequencyMap.put(character, frequency) != null) {
                    throw new IOException("Invalid frequency table!");
                }
            }

            // Verify frequency information.
            long totalFrequency = 0;

            for (int frequency : frequencyMap.values()) {
                totalFrequency += frequency;
            }

            if (totalFrequency != originalLength ||
                    uniqueCharacters != frequencyMap.size()) {
                throw new IOException("Invalid frequency information!");
            }

            // Step 4: Read encoded bit length.
            int bitLength = dis.readInt();

            if (bitLength < 0) {
                throw new IOException("Invalid encoded bit length!");
            }

            // Step 5: Read compressed bytes.
            int byteLength = (bitLength + 7) / 8;

            byte[] compressedBytes = new byte[byteLength];

            dis.readFully(compressedBytes);

            // Reject unexpected trailing data.
            if (dis.read() != -1) {
                throw new IOException("Unexpected data in compressed file!");
            }

            // Step 6: Handle an empty original file.
            if (originalLength == 0) {

                if (uniqueCharacters != 0 || bitLength != 0) {
                    throw new IOException("Invalid empty file!");
                }

                Files.writeString(
                        Path.of(outputPath),
                        "",
                        StandardCharsets.UTF_8);

                System.out.println("Empty file decompressed successfully!");
                return;
            }

            if (uniqueCharacters == 0 || bitLength == 0) {
                throw new IOException("Invalid compressed data!");
            }

            // Step 7: Rebuild the original Huffman Tree.
            HuffmanTree tree = new HuffmanTree();

            HuffmanNode root = tree.buildTree(frequencyMap);

            // Step 8: Decode compressed bits.
            StringBuilder decodedText = new StringBuilder();

            // Special case: only one unique character exists.
            // Such a Huffman Tree contains only a root node.
            if (root.left == null && root.right == null) {

                if (bitLength != originalLength) {
                    throw new IOException("Invalid single-character encoding!");
                }

                for (int i = 0; i < bitLength; i++) {

                    int bit = (compressedBytes[i / 8] >>> (7 - (i % 8))) & 1;

                    if (bit != 0) {
                        throw new IOException("Invalid single-character encoding!");
                    }

                    decodedText.append(root.character);
                }

            } else {

                HuffmanNode current = root;

                for (int i = 0; i < bitLength; i++) {

                    // Extract one bit from the compressed byte.
                    int bit = (compressedBytes[i / 8] >>> (7 - (i % 8))) & 1;

                    current = (bit == 0) ? current.left : current.right;

                    if (current == null) {
                        throw new IOException("Invalid Huffman encoding!");
                    }

                    // Leaf node represents one decoded character.
                    if (current.left == null && current.right == null) {

                        decodedText.append(current.character);

                        // Restart traversal from the root.
                        current = root;

                        if (decodedText.length() > originalLength) {
                            throw new IOException("Decoded data exceeds original length!");
                        }
                    }
                }

                // Ensure the final code ends at the root.
                if (current != root) {
                    throw new IOException("Incomplete Huffman encoding!");
                }
            }

            // Verify original character count.
            if (decodedText.length() != originalLength) {
                throw new IOException("Decompression verification failed!");
            }

            // Step 9: Save the restored text.
            Files.writeString(
                    Path.of(outputPath),
                    decodedText.toString(),
                    StandardCharsets.UTF_8);

            System.out.println("\nFile decompressed successfully!");
            System.out.println("Output: " + outputPath);
            System.out.println("Restored characters: " + decodedText.length());
        }
    }
}
