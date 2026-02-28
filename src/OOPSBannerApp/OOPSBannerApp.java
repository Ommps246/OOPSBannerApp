public class OOPSBannerApp{
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   OOPS STAR PATTERN - KEY CONCEPTS");
        System.out.println("========================================\n");

        // ------------------------------------------
        // KEY CONCEPT 1: ARRAY INITIALIZATION
        // ------------------------------------------
        // Creating a String array to hold pattern lines
        //
        // KEY CONCEPT 2: INLINE INITIALIZATION
        // ------------------------------------------
        // Using array literal {} to declare, initialize,
        // and populate in a single statement
        //
        // KEY CONCEPT 3: METHOD INVOCATION IN INITIALIZERS
        // ------------------------------------------
        // Calling String.join() directly within the array
        // initialization to combine letters into lines

        String[] banner = {
                // String.join(delimiter, elements) - Method used in each initializer
                String.join("     ", "*****", "*****", "*****", "*****"),
                String.join("     ", "*   *", "*   *", "*   *", "*    "),
                String.join("     ", "*   *", "*   *", "*****", "*    "),
                String.join("     ", "*   *", "*   *", "*   ", "*    "),
                String.join("     ", "*****", "*****", "*   ", "*****")
        };

        // ------------------------------------------
        // KEY CONCEPT 4: ENHANCED FOR LOOP
        // ------------------------------------------
        // Using for-each loop to iterate through array
        // Clean, concise iteration without index management

        System.out.println("--- OUTPUT ---\n");

        for (String line : banner) {
            System.out.println(line);
        }

        System.out.println("\n========================================");
        System.out.println("   KEY CONCEPTS USED:");
        System.out.println("========================================");
        System.out.println("1. Array Initialization");
        System.out.println("2. Inline Initialization");
        System.out.println("3. Method Invocation in Initializers");
        System.out.println("4. Enhanced For Loop");

    }
}