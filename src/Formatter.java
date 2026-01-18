
public class Formatter {

    public static String success(String message) {
        return "✅ SUCCESS: " + message;
    }

    public static String error(String message) {
        return "❌ ERROR: " + message;
    }

    public static String warning(String message) {
        return "⚠️  WARNING: " + message;
    }

    public static String info(String message) {
        return "ℹ️  INFO: " + message;
    }

    public static String header(String title) {
        int totalWidth = 63;
        int padding = (totalWidth - title.length() - 2) / 2;
        String line = "═".repeat(totalWidth);
        String spaces = " ".repeat(padding);
        return "\n" + "╔" + line + "╗\n" + "║" + spaces + title + spaces + (title.length() % 2 == 0 ? " " : "") + "║\n" + "╚" + line + "╝\n";
    }

    public static String separator() {
        return "─".repeat(100);
    }

    public static String doubleSeparator() {
        return "═".repeat(100);
    }
}
