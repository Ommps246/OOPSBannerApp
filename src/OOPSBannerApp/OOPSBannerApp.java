package OOPSBannerApp;

import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   OOPS BANNER - UC8 HASHMAP IMPLEMENTATION");
        System.out.println("========================================\n");

        // Initialize the HashMap with character patterns
        Map<Character, String[]> patternMap = createPatternMap();

        // Display available characters
        System.out.print("Available characters: ");
        for (Character ch : patternMap.keySet()) {
            System.out.print(ch + " ");
        }
        System.out.println();

        // Build OOPS word using HashMap lookup (returns String[][])
        String[][] oopsPatterns = buildWordPatterns("OOPS", patternMap);

        // Render the banner using StringBuilder
        String[] banner = renderBanner(oopsPatterns);

        // Display the final banner
        System.out.println("\n--- OUTPUT ---\n");

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\n========================================");
        System.out.println("   UC8 KEY CONCEPTS");
        System.out.println("========================================");
        System.out.println("✓ HashMap: Character to Pattern mapping");
        System.out.println("✓ Easy lookup: patternMap.get('O')");
        System.out.println("✓ Reusability: Centralized pattern storage");
        System.out.println("✓ StringBuilder in nested loops");
        System.out.println("✓ Maintainability & Scalability");

    }

    // ============================================
    // HASHMAP CREATION METHOD
    // Centralized pattern storage using HashMap
    // ============================================

    public static Map<Character, String[]> createPatternMap() {

        Map<Character, String[]> patternMap = new HashMap<>();

        // Pattern for 'O'
        patternMap.put('O', new String[] {
                "*****",
                "*   *",
                "*   *",
                "*   *",
                "*****"
        });

        // Pattern for 'P'
        patternMap.put('P', new String[] {
                "*****",
                "*   *",
                "*****",
                "*    ",
                "*    "
        });

        // Pattern for 'S'
        patternMap.put('S', new String[] {
                " *** ",
                "*   *",
                "**** ",
                "    *",
                "**** "
        });

        return patternMap;
    }

    // ============================================
    // BUILD WORD PATTERNS METHOD
    // Returns String[][] (array of pattern arrays)
    // ============================================

    public static String[][] buildWordPatterns(String word, Map<Character, String[]> patternMap) {

        // Changed from String[] to String[][] to hold pattern arrays
        String[][] patterns = new String[word.length()][5];

        // HashMap lookup for each character
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (patternMap.containsKey(ch)) {
                patterns[i] = patternMap.get(ch);  // Get the String[] directly
            }
        }

        return patterns;
    }

    // ============================================
    // RENDER BANNER METHOD
    // Uses StringBuilder within nested loops
    // ============================================

    public static String[] renderBanner(String[][] patterns) {

        int rows = 5;
        String[] banner = new String[rows];

        // Outer loop: iterate through each row
        for (int row = 0; row < rows; row++) {

            // StringBuilder for efficient string concatenation
            StringBuilder sb = new StringBuilder();

            // Inner loop: combine each pattern's row
            for (int i = 0; i < patterns.length; i++) {

                sb.append(patterns[i][row]);

                // Add spacing between letters (except after last)
                if (i < patterns.length - 1) {
                    sb.append("  ");
                }
            }

            banner[row] = sb.toString();
        }

        return banner;
    }
}