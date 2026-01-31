package parser;

public class CodeCleaner {

    public static String cleanCode(String code) {

        // Remove multi-line comments /* ... */
        code = code.replaceAll("(?s)/\\*.*?\\*/", "");

        // Remove single-line comments // ...
        code = code.replaceAll("//.*", "");

        // Remove extra whitespace
        code = code.replaceAll("\\s+", " ");

        return code.trim();
    }
}
