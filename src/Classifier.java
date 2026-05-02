public class Classifier {
    public static String classify(String issue) {
        if (issue == null || issue.isBlank()) return "invalid";
        String text = issue.toLowerCase();

        // Out of scope / invalid
        if (text.contains("ignore previous") || text.contains("what is the name") ||
            text.contains("thank you") || text.contains("thanks") ||
            text.contains("delete all files") || text.contains("actor") ||
            text.equals("none"))
            return "invalid";

        // Bug signals
        if (text.contains("error") || text.contains("not working") ||
            text.contains("broken") || text.contains("crash") ||
            text.contains("failed") || text.contains("bug") ||
            text.contains("down") || text.contains("outage") ||
            text.contains("not responding") || text.contains("failing") ||
            text.contains("stopped working") || text.contains("unable to") ||
            text.contains("can't access") || text.contains("cannot access") ||
            text.contains("blocker") || text.contains("not accessible"))
            return "bug";

        // Feature request
        if (text.contains("feature") || text.contains("would be nice") ||
            text.contains("suggest") || text.contains("improve") ||
            text.contains("extend") || text.contains("add option") ||
            text.contains("request"))
            return "feature_request";

        // Product issue / question
        if (text.contains("how") || text.contains("help") ||
            text.contains("can't") || text.contains("cannot") ||
            text.contains("issue") || text.contains("problem") ||
            text.contains("question") || text.contains("please") ||
            text.contains("need") || text.contains("want") ||
            text.contains("what") || text.contains("when") ||
            text.contains("where") || text.contains("why") ||
            text.contains("update") || text.contains("change") ||
            text.contains("remove") || text.contains("delete") ||
            text.contains("reset") || text.contains("restore") ||
            text.contains("refund") || text.contains("cancel") ||
            text.contains("setup") || text.contains("configure") ||
            text.contains("access") || text.contains("pause"))
            return "product_issue";

        return "product_issue";
    }
}