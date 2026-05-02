import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CSVParser {

    public static List<String[]> parse(String filePath) throws IOException {
        // Read all bytes and normalize line endings
        byte[] bytes = Files.readAllBytes(Paths.get(filePath));
        String content = new String(bytes, "UTF-8")
                            .replace("\r\n", "\n")
                            .replace("\r", "\n");

        List<String[]> rows = new ArrayList<>();
        List<String> rawRows = splitIntoRows(content);

        System.out.println("DEBUG: Total raw rows found: " + rawRows.size());

        for (String row : rawRows) {
            if (!row.isBlank()) {
                rows.add(parseRow(row));
            }
        }
        return rows;
    }

    private static List<String> splitIntoRows(String content) {
        List<String> rows = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        int len = content.length();

        for (int i = 0; i < len; i++) {
            char c = content.charAt(i);

            if (c == '"') {
                // Check for escaped quote ""
                if (inQuotes && i + 1 < len && content.charAt(i + 1) == '"') {
                    current.append('"');
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                    current.append(c);
                }
            } else if (c == '\n' && !inQuotes) {
                String row = current.toString().trim();
                if (!row.isBlank()) rows.add(row);
                current.setLength(0);
            } else {
                current.append(c);
            }
        }

        // Capture last row if no trailing newline
        String last = current.toString().trim();
        if (!last.isBlank()) rows.add(last);

        return rows;
    }

    private static String[] parseRow(String row) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < row.length(); i++) {
            char c = row.charAt(i);

            if (c == '"') {
                if (inQuotes && i + 1 < row.length() && row.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                fields.add(field.toString().trim());
                field.setLength(0);
            } else {
                field.append(c);
            }
        }
        fields.add(field.toString().trim());
        return fields.toArray(new String[0]);
    }
}