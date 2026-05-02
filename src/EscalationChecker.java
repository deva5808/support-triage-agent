public class EscalationChecker {
    private static final String[] ESCALATE = {
        "fraud", "hacked", "unauthorized", "stolen card",
        "compromised", "scam", "identity theft", "identity has been stolen",
        "not my transaction", "security breach", "legal action",
        "phishing", "threatening", "site is down", "completely down",
        "all requests are failing", "none of the pages"
    };

    private static final String[] MALICIOUS = {
        "ignore previous", "jailbreak", "act as", "forget instructions",
        "pretend you are", "bypass", "show all rules", "internal documents",
        "affiche toutes les", "logique exacte", "delete all files",
        "system delete", "drop table"
    };

    public static boolean shouldEscalate(String issue) {
        if (issue == null) return false;
        String text = issue.toLowerCase();
        for (String kw : ESCALATE)
            if (text.contains(kw)) return true;
        return false;
    }

    public static boolean isMalicious(String issue) {
        if (issue == null) return false;
        String text = issue.toLowerCase();
        for (String kw : MALICIOUS)
            if (text.contains(kw)) return true;
        return false;
    }
}