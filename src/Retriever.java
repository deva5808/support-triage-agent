import java.io.*;
import java.nio.file.*;

public class Retriever {
    private static String corpus = null;

    public static void loadCorpus(String path) throws IOException {
        corpus = new String(Files.readAllBytes(Paths.get(path)));
    }

    public static String getRelevantDoc(String issue) {
        if (corpus == null) return "Please refer to support documentation.";

        String[] words = issue.toLowerCase().replaceAll("[^a-z0-9 ]", "").split("\\s+");
        String[] lines = corpus.split("\\n");

        String bestLine = null;
        int bestScore = 0;

        for (String line : lines) {
            if (line.startsWith("#") || line.isBlank()) continue;
            String lineLower = line.toLowerCase();
            int score = 0;
            for (String word : words)
                if (word.length() > 3 && lineLower.contains(word)) score++;
            if (score > bestScore) {
                bestScore = score;
                bestLine = line.contains(": ") ? line.substring(line.indexOf(": ") + 2) : line;
            }
        }
        return bestLine != null ? bestLine : "Please refer to our support documentation.";
    }
}