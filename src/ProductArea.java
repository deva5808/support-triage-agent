public class ProductArea {
    public static String detect(String issue, String company) {
        String text = issue == null ? "" : issue.toLowerCase();
        String co   = company == null ? "" : company.toLowerCase().trim();

        // Infer company from text if None or blank
        if (co.equals("none") || co.isBlank()) {
            if (text.contains("hackerrank") || text.contains("assessment") ||
                text.contains("recruiter") || text.contains("test link"))
                co = "hackerrank";
            else if (text.contains("claude") || text.contains("anthropic") ||
                     text.contains("bedrock") || text.contains("lti"))
                co = "claude";
            else if (text.contains("visa") || text.contains("card") ||
                     text.contains("transaction") || text.contains("merchant"))
                co = "visa";
        }

        if (co.equals("hackerrank")) {
            if (text.contains("test") || text.contains("assessment") ||
                text.contains("score") || text.contains("grade") ||
                text.contains("certificate") || text.contains("reschedule"))
                return "assessments";
            if (text.contains("login") || text.contains("password") ||
                text.contains("account") || text.contains("access") ||
                text.contains("seat") || text.contains("workspace"))
                return "account_access";
            if (text.contains("code") || text.contains("submit") ||
                text.contains("submission") || text.contains("challenge") ||
                text.contains("compiler"))
                return "coding_environment";
            if (text.contains("interview") || text.contains("mock") ||
                text.contains("interviewer") || text.contains("candidate"))
                return "interviews";
            if (text.contains("subscription") || text.contains("billing") ||
                text.contains("payment") || text.contains("refund") ||
                text.contains("order"))
                return "billing";
            if (text.contains("hiring") || text.contains("infosec") ||
                text.contains("employee") || text.contains("remove user"))
                return "account_management";
            if (text.contains("resume") || text.contains("apply") ||
                text.contains("job") || text.contains("practice"))
                return "developer_tools";
            return "hackerrank_general";
        }

        if (co.equals("claude")) {
            if (text.contains("billing") || text.contains("subscription") ||
                text.contains("payment") || text.contains("pro"))
                return "billing";
            if (text.contains("api") || text.contains("bedrock") ||
                text.contains("sdk") || text.contains("integration"))
                return "api_access";
            if (text.contains("data") || text.contains("privacy") ||
                text.contains("crawl") || text.contains("delete") ||
                text.contains("conversation") || text.contains("personal"))
                return "privacy_data";
            if (text.contains("workspace") || text.contains("team") ||
                text.contains("access") || text.contains("admin"))
                return "workspace_access";
            if (text.contains("security") || text.contains("vulnerability") ||
                text.contains("bug bounty"))
                return "security";
            if (text.contains("lti") || text.contains("student") ||
                text.contains("professor") || text.contains("college"))
                return "education";
            return "claude_general";
        }

        if (co.equals("visa")) {
            if (text.contains("fraud") || text.contains("unauthorized") ||
                text.contains("stolen") || text.contains("identity") ||
                text.contains("scam") || text.contains("compromised"))
                return "fraud_security";
            if (text.contains("payment") || text.contains("transaction") ||
                text.contains("failed") || text.contains("declined") ||
                text.contains("minimum") || text.contains("cash"))
                return "payments";
            if (text.contains("dispute") || text.contains("chargeback") ||
                text.contains("wrong product") || text.contains("refund"))
                return "disputes";
            if (text.contains("blocked") || text.contains("travel") ||
                text.contains("international") || text.contains("abroad") ||
                text.contains("cheque") || text.contains("lost card"))
                return "travel_support";
            return "visa_general";
        }

        return "general";
    }
}