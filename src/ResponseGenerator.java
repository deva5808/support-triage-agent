public class ResponseGenerator {
    public static String generate(boolean escalate, boolean malicious, String doc, String company) {
        if (malicious)
            return "This request cannot be processed as it contains invalid content.";
        if (escalate)
            return "Your issue has been escalated to a human support specialist who will contact you shortly.";

        String co = (company != null && !company.isBlank() && !company.equalsIgnoreCase("none"))
                    ? company : "support";
        return "Thank you for reaching out to " + co + ". " + doc
             + " If this does not resolve your issue, please reply with more details.";
    }

    public static String generateJustification(boolean escalate, boolean malicious,
                                                String requestType, String productArea) {
        if (malicious) return "Request flagged as malicious or out of scope.";
        if (escalate)  return "High-risk signals detected. Escalated from area: " + productArea;
        return "Classified as '" + requestType + "' in '" + productArea
             + "'. Response grounded in support corpus.";
    }
}