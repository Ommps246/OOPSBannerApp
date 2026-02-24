package OOPSBannerApp;

public class OOPSBannerApp {

    public static void main(String[] args) {
        String[] row1 = {
                "*****     *****     *****     *****",
                "*   *     *   *     *   *    **    ",
                "*   *     *   *     *****   ** ",
                "*   *     *   *     *         *****",
                "*   *     *   *     *              **",
                "*****     *****     *         *****"
        };

        // Print using String.join() with newline as delimiter
        System.out.println(String.join("\n", row1));
    }
}