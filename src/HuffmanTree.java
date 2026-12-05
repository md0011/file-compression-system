import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTree {

    // Build tree from input text
    public HuffmanNode buildTree(String text) {

        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(
                ch,
                frequencyMap.getOrDefault(ch, 0) + 1
            );
        }

        return buildTree(frequencyMap);
    }

    // Build tree from an existing frequency map
    // This method is also used during decompression.
    public HuffmanNode buildTree(
            Map<Character, Integer> frequencyMap) {

        if (frequencyMap.isEmpty()) {
            return null;
        }

        // PriorityQueue always removes the lowest-frequency node first.
        // minCharacter provides a consistent tie-breaking rule.
        PriorityQueue<HuffmanNode> priorityQueue =
            new PriorityQueue<>((a, b) -> {

                int result = Integer.compare(
                    a.frequency, b.frequency
                );

                if (result != 0) {
                    return result;
                }

                return Character.compare(
                    a.minCharacter, b.minCharacter
                );
            });

        // Create leaf nodes for every unique character.
        for (Map.Entry<Character, Integer> entry
                : frequencyMap.entrySet()) {

            HuffmanNode node = new HuffmanNode(
                entry.getKey(),
                entry.getValue()
            );

            priorityQueue.add(node);
        }

        // Combine the two lowest-frequency nodes repeatedly.
        while (priorityQueue.size() > 1) {

            HuffmanNode left = priorityQueue.poll();
            HuffmanNode right = priorityQueue.poll();

            HuffmanNode parent = new HuffmanNode(
                '\0',
                left.frequency + right.frequency
            );

            parent.left = left;
            parent.right = right;

            // Maintain the smallest character in this subtree.
            parent.minCharacter = (char) Math.min(
                left.minCharacter,
                right.minCharacter
            );

            priorityQueue.add(parent);
        }

        return priorityQueue.poll();
    }

    // Generate Huffman codes for each character.
    public HashMap<Character, String> generateCodes(
            HuffmanNode root) {

        HashMap<Character, String> codes = new HashMap<>();

        if (root == null) {
            return codes;
        }

        generateCodesRecursive(root, "", codes);

        return codes;
    }

    // Recursively traverse the tree to generate binary codes.
    private void generateCodesRecursive(
            HuffmanNode node,
            String code,
            HashMap<Character, String> codes) {

        if (node == null) {
            return;
        }

        // Leaf node represents an actual character.
        if (node.left == null && node.right == null) {

            codes.put(
                node.character,
                code.isEmpty() ? "0" : code
            );

            return;
        }

        // Left branch represents 0.
        generateCodesRecursive(node.left, code + "0", codes);

        // Right branch represents 1.
        generateCodesRecursive(node.right, code + "1", codes);
    }
}
