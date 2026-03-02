public class BannerApp {

    public static void main(String[] args) {
        // Build banner letter lines
        String[] o = buildO();
        String[] p = buildP();
        String[] s = buildS();

        // Combine lines into full banner
        int height = o.length; // each letter is same height
        String[] banner = new String[height];

        for (int i = 0; i < height; i++) {
            banner[i] = o[i] + "   " + p[i] + "   " + s[i];  
        }

        // Display
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // Static helper method for 'O'
    public static String[] buildO() {
        return new String[]{
            "  OOO  ",
            " O   O ",
            "O     O",
            "O     O",
            " O   O ",
            "  OOO  "
        };
    }

    // Static helper method for 'P'
    public static String[] buildP() {
        return new String[]{
            "PPPPP  ",
            "P    P ",
            "PPPPP  ",
            "P      ",
            "P      ",
            "P      "
        };
    }

    // Static helper method for 'S'
    public static String[] buildS() {
        return new String[]{
            " SSSSS ",
            "S      ",
            " SSSS  ",
            "     S ",
            "S    S ",
            " SSSS  "
        };
    }
}