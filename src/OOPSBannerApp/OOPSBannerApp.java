package OOPSBannerApp;

public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   OOPS BANNER - MODULAR PROGRAMMING");
        System.out.println("========================================\n");

        // Get letter patterns using helper methods
        String[] letterO = getLetterO();
        String[] letterP = getLetterP();
        String[] letterS = getLetterS();

        // Build banner - pass String[] arrays directly
        String[] banner = buildBanner(letterO, letterO, letterP, letterS);

        // Loop-based rendering system
        System.out.println("--- OUTPUT ---\n");

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\n========================================");
        System.out.println("   DRY PRINCIPLE APPLIED");
        System.out.println("========================================");
        System.out.println("✓ getLetterO() reused for both O's");
        System.out.println("✓ Modular, maintainable code");
        System.out.println("✓ Easy to modify individual letters");

    }

    /**
     * Returns the pattern for letter 'O'
     */
    public static String[] getLetterO() {
        String[] o = {
                "*****",
                "*   *",
                "*   *",
                "*   *",
                "*****"
        };
        return o;
    }

    /**
     * Returns the pattern for letter 'P'
     */
    public static String[] getLetterP() {
        String[] p = {
                "*****",
                "*   *",
                "*****",
                "*",
                "*"
        };
        return p;
    }

    /**
     * Returns the pattern for letter 'S'
     */
    public static String[] getLetterS() {
        String[] s = {
                " *** ",
                "*   *",
                "   * ",
                "*   *",
                " *** "
        };
        return s;
    }

    /**
     * Builds the complete banner from letter arrays
     * FIX: Changed from String... to String[]... (array of String arrays)
     */
    public static String[] buildBanner(String[]... letters) {

        // Create array to hold complete banner (5 rows)
        String[] banner = new String[5];

        // Build each row by combining letters
        for (int row = 0; row < 5; row++) {
            StringBuilder sb = new StringBuilder();

            // Combine each letter in the row
            for (int i = 0; i < letters.length; i++) {
                sb.append(letters[i][row]);

                // Add spacing between letters (except after last)
                if (i < letters.length - 1) {
                    sb.append("     ");
                }
            }

            banner[row] = sb.toString();
        }

        return banner;
    }

}