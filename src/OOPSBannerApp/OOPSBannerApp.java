package OOPSBannerApp;

public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   OOPS BANNER - UC7 OOP IMPLEMENTATION");
        System.out.println("========================================\n");

        // Display available characters
        CharacterPatternMap.displayAvailableCharacters();

        // Build OOPS banner using CharacterPatternMap
        String[] banner = CharacterPatternMap.buildWord("OOPS");

        // Render the banner using enhanced for loop
        System.out.println("\n--- OOPS BANNER OUTPUT ---\n");

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\n========================================");
        System.out.println("   UC7 KEY CONCEPTS");
        System.out.println("========================================");
        System.out.println("✓ Static Inner Class: CharacterPatternMap");
        System.out.println("✓ Encapsulation: character + pattern");
        System.out.println("✓ Constructor, Getters, StringBuilder");
        System.out.println("✓ Single Responsibility Principle");
        System.out.println("✓ Abstraction & Reusability");

    }

    // ============================================
    // INNER CLASS 1: CharacterPattern
    // Encapsulates character data and its pattern
    // ============================================

    /**
     * Represents a single character with its ASCII art pattern
     * Encapsulates: character, pattern array
     */
    public static class CharacterPattern {

        private char character;
        private String[] pattern;

        // Constructor - initializes character and pattern
        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter for character
        public char getCharacter() {
            return character;
        }

        // Getter for full pattern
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

        @Override
        public String toString() {
            return "CharacterPattern [character=" + character + ", pattern="
                    + String.join(", ", pattern) + "]";
        }
    }

    // ============================================
    // INNER CLASS 2: CharacterPatternMap
    // Stores and manages character-pattern mappings
    // ============================================

    /**
     * Static inner class that stores mappings of characters
     * to their ASCII art patterns
     */
    public static class CharacterPatternMap {

        // Private static array - encapsulated pattern storage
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

        // Static getter - retrieves pattern for a character
        public static CharacterPattern getPattern(char ch) {
            for (CharacterPattern cp : patterns) {
                if (cp.getCharacter() == ch) {
                    return cp;
                }
            }
            return null;
        }

        // Static method to build word from character patterns
        public static String[] buildWord(String word) {
            CharacterPattern[] charPatterns = new CharacterPattern[word.length()];

            // Convert each character to its pattern
            for (int i = 0; i < word.length(); i++) {
                charPatterns[i] = getPattern(word.charAt(i));
            }

            // Use StringBuilder for efficient string concatenation
            return buildBanner(charPatterns);
        }

        // Static helper method - builds banner from patterns
        private static String[] buildBanner(CharacterPattern[] charPatterns) {
            int height = 5; // All patterns have 5 rows
            String[] banner = new String[height];

            for (int row = 0; row < height; row++) {
                StringBuilder sb = new StringBuilder();

                for (int i = 0; i < charPatterns.length; i++) {
                    if (charPatterns[i] != null) {
                        sb.append(charPatterns[i].getRow(row));
                    }

                    // Add spacing between characters
                    if (i < charPatterns.length - 1) {
                        sb.append("     ");
                    }
                }

                banner[row] = sb.toString();
            }

            return banner;
        }

        // Display available characters
        public static void displayAvailableCharacters() {
            System.out.print("Available characters in library: ");
            for (CharacterPattern cp : patterns) {
                System.out.print(cp.getCharacter() + " ");
            }
            System.out.println();
        }
    }

}