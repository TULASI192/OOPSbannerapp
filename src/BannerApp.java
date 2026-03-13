public class BannerApp {

    // Method to build pattern for letter O
    public static String getOPattern() {
        return String.join("\n",
                " *** ",
                            "*   *",
                            "*   *",
                            "*   *",
                            "*   *",
                            "*   *",
                            " *** ");
    }

    // Method to build pattern for letter P
    public static String getPPattern() {
        return String.join("\n",
    "**** ",  
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    ");
    }

    // Method to build pattern for letter S
    public static String getSPattern() {
        return String.join("\n",
    " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** ");
    }

    public static void main(String[] args) {

        // Build banner lines using helper methods
        String[] o = getOPattern().split("\n");
        String[] p = getPPattern().split("\n");
        String[] s = getSPattern().split("\n");

        // Loop to print OOPS banner
        for (int i = 0; i < 7; i++) {
            System.out.println(o[i] + "  " + o[i] + "  " + p[i] + "  " + s[i]);
        }
    }
}