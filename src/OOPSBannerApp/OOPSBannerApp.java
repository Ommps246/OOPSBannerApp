package OOPSBannerApp;

public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   OOPS BANNER - OOP STRUCTURE (UC7)");
        System.out.println("========================================\n");

        // Get character patterns using the CharacterPatternMap inner class
        CharacterPattern letterO = CharacterPatternMap.getPattern('O');
        CharacterPattern letterP = CharacterPatternMap.getPattern('P');
        CharacterPattern letterS = CharacterPatternMap.getPattern('S');

        // Build and display the "OOPS" banner
        String[] banner = buildBanner(letterO, letterO, letterP, letterS);

        // Loop-based rendering system
        System.out.println("--- OUTPUT ---\n");

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\n========================================");
        System.out.println("   OOP PRINCIPLES APPLIED");
        System.out.println("========================================");
        System.out.println("✓ CharacterPatternMap: Static inner class");
        System.out.println("✓ Encapsulation: Character + Pattern");
        System.out.println("✓ Single Responsibility Principle");
        System.out.println("✓ Reusable and scalable design");

    }

    /**
     * Builds the complete banner from CharacterPattern objects
     */
    public static String[] buildBanner(CharacterPattern... patterns) {

        // Create array to hold complete banner (5 rows)
        String[] banner = new String[5];

        // Build each row using StringBuilder for efficiency
        for (int row = 0; row < 5; row++) {
            StringBuilder sb = new StringBuilder();

            // Combine each character pattern in the row
            for (int i = 0; i < patterns.length; i++) {
                sb.append(patterns[i].getRow(row));

                // Add spacing between characters (except after last)
                if (i < patterns.length - 1) {
                    sb.append("     ");
                }
            }

            banner[row] = sb.toString();
        }

        return banner;
    }

    // ============================================
    // STATIC INNER CLASS: CharacterPatternMap
    // Encapsulates characters and their patterns
    // ============================================

    /**
     * Static inner class that encapsulates a character
     * and its corresponding ASCII art pattern
     */
    public static class CharacterPattern {

        private char character;
        private String[] pattern;

        // Constructor
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter for character
        public char getCharacter() {
            return character;
        }

        // Getter for pattern
        public String[] getPattern() {
            return pattern;
        }

        // Get specific row from pattern
        public String getRow(int rowIndex) {
            return pattern[rowIndex];
        }

        // Get pattern height
        public int getHeight() {
            return pattern.length;
        }
    }

    // ============================================
    // STATIC INNER CLASS: CharacterPatternMap
    // Stores mappings of characters to patterns
    // ============================================

    /**
     * Static inner class that stores character to pattern mappings
     * Provides centralized pattern management
     */
    public static class CharacterPatternMap {

        // Private static array to store character-pattern mappings
        private static final CharacterPattern[] patterns = {
                new CharacterPattern('O', new String[] {
                        "*****",
                        "*   *",
                        "*   *",
                        "*   *",
                        "*****"
                }),
                new CharacterPattern('P', new String[] {
                        "*****",
                        "*   *",
                        "*****",
                        "*",
                        "*"
                }),
                new CharacterPattern('S', new String[] {
                        " *** ",
                        "*   *",
                        "   * ",
                        "*   *",
                        " *** "
                })
        };

        /**
         * Static method to retrieve pattern for a given character
         */
        public static CharacterPattern getPattern(char ch) {
            for (CharacterPattern cp : patterns) {
                if (cp.getCharacter() == ch) {
                    return cp;
                }
            }
            return null;
        }

        /**
         * Method to display all available characters
         */
        public static void displayAvailableCharacters() {
            System.out.print("Available characters: ");
            for (CharacterPattern cp : patterns) {
                System.out.print(cp.getCharacter() + " ");
            }
            System.out.println();
        }
    }

}