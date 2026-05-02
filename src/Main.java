import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Support Triage Agent Starting ===\n");

            Retriever.loadCorpus("data/support_corpus.txt");

            List<String[]> rows = CSVParser.parse("data/support_tickets.csv");
            System.out.println("DEBUG: Total rows parsed (inc header): " + rows.size() + "\n");

            FileWriter writer = new FileWriter("output/results.csv");
            writer.write("status,product_area,response,justification,request_type\n");

            int count = 0;
            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);

                String issue   = row.length > 0 ? row[0].trim() : "";
                String subject = row.length > 1 ? row[1].trim() : "";
                String company = row.length > 2 ? row[2].trim() : "";

                if (issue.isBlank()) continue;

                String combined      = issue + " " + subject;
                boolean malicious    = EscalationChecker.isMalicious(combined);
                boolean escalate     = !malicious && EscalationChecker.shouldEscalate(combined);
                String requestType   = Classifier.classify(combined);
                String productArea   = ProductArea.detect(combined, company);
                String doc           = Retriever.getRelevantDoc(combined);
                String response      = ResponseGenerator.generate(escalate, malicious, doc, company);
                String justification = ResponseGenerator.generateJustification(
                                        escalate, malicious, requestType, productArea);
                String status        = (escalate || malicious) ? "escalated" : "replied";

                System.out.printf("[%d] %-12s | %-22s | %s%n",
                    ++count, status, productArea, requestType);

                writer.write(String.format("\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"%n",
                    status, productArea,
                    response.replace("\"", "'"),
                    justification.replace("\"", "'"),
                    requestType));
            }

            writer.close();
            System.out.println("\n=== Done! " + count + " tickets processed → output/results.csv ===");

        } catch (Exception e) {
            System.out.println("\n ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}