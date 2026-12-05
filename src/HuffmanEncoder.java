import java.util.HashMap;

public class HuffmanEncoder {

    public String encode(String text, HashMap<Character, String> codes) {

        StringBuilder encodedText = new StringBuilder();

        for (char ch : text.toCharArray()) {

            encodedText.append(codes.get(ch));

        }

        return encodedText.toString();
    }
}
