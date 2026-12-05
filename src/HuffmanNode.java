public class HuffmanNode {

    char character;
    int frequency;

    // Smallest character in this node's subtree.
    // Used to break frequency ties consistently.
    char minCharacter;

    HuffmanNode left;
    HuffmanNode right;

    public HuffmanNode(char character, int frequency) {

        this.character = character;
        this.frequency = frequency;
        this.minCharacter = character;

        this.left = null;
        this.right = null;
    }
}
