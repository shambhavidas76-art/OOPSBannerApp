import java.util.HashMap;
import java.util.Map;

public class BannerApp {

    public static void main(String[] args) {
        String text = "OOPS";

        // Build the banner patterns for the input text
        String[] banner = buildBanner(text);

        // Print the banner
        for (String line : banner) {
            System.out.println(line);
        }
    }

    public static String[] buildBanner(String text) {
        int height = CharacterPatternMap.BANNER_HEIGHT;
        String[] result = new String[height];

        // Initialize empty lines
        for (int i = 0; i < height; i++) {
            result[i] = "";
        }

        // For each character in the text, append corresponding ASCII lines
        for (char ch : text.toUpperCase().toCharArray()) {
            CharacterPattern pattern = CharacterPatternMap.getPattern(ch);
            if (pattern != null) {
                for (int i = 0; i < height; i++) {
                    result[i] += pattern.getLines()[i] + "   ";
                }
            }
        }

        return result;
    }

    /**
     * Static inner class to encapsulate character patterns
     */
    static class CharacterPattern {
        private char character;
        private String[] lines;

        public CharacterPattern(char character, String[] lines) {
            this.character = character;
            this.lines = lines;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getLines() {
            return lines;
        }
    }

    static class CharacterPatternMap {
        private static final Map<Character, CharacterPattern> map = new HashMap<>();
        public static final int BANNER_HEIGHT = 6;

        static {
            map.put('O', new CharacterPattern('O', new String[]{
                "  OOO  ",
                " O   O ",
                "O     O",
                "O     O",
                " O   O ",
                "  OOO  "
            }));
            map.put('P', new CharacterPattern('P', new String[]{
                "PPPPP  ",
                "P    P ",
                "PPPPP  ",
                "P      ",
                "P      ",
                "P      "
            }));
            map.put('S', new CharacterPattern('S', new String[]{
                " SSSSS ",
                "S      ",
                " SSSS  ",
                "     S ",
                "S    S ",
                " SSSS  "
            }));
        }

        public static CharacterPattern getPattern(char c) {
            return map.get(c);
        }
    }
}