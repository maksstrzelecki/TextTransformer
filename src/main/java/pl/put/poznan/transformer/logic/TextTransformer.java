package pl.put.poznan.transformer.logic;

import java.util.Locale;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

public class TextTransformer {

    private static final Pattern WORD_START = Pattern.compile("(?<![\\p{L}\\p{M}])\\p{L}");
    private static final Pattern REPETITIONS = Pattern.compile("(?U)\\b(\\w+)\\b(?:\\s+\\1\\b)+");
    private static final Pattern EXPAND_ABBREVIATIONS =
            Pattern.compile("(?iu)(?<![\\p{L}\\p{M}])(prof|dr|mgr|inż)(?![\\p{L}\\p{M}])");
    private static final Map<String, UnaryOperator<String>> OPERATIONS = Map.of(
            "upper", text -> text.toUpperCase(Locale.ROOT),
            "lower", text -> text.toLowerCase(Locale.ROOT),
            "capitalize", text -> WORD_START.matcher(text)
                    .replaceAll(match -> match.group().toUpperCase(Locale.ROOT)),
            "remove-duplicates", text -> REPETITIONS.matcher(text).replaceAll("$1"),
            "expand", TextTransformer::expandAbbreviations,
            "escape", TextTransformer::escapeHtml
    );

    private final String[] transforms;

    public TextTransformer(String[] transforms) {
        this.transforms = transforms.clone();
    }

    public String transform(String text) {
        for (String name : transforms) {
            UnaryOperator<String> operation = OPERATIONS.get(name.trim().toLowerCase(Locale.ROOT));
            if (operation == null) {
                throw new IllegalArgumentException("Unknown transformation: " + name);
            }
            text = operation.apply(text);
        }
        return text;
    }

    private static String expandAbbreviations(String text) {
        return EXPAND_ABBREVIATIONS.matcher(text).replaceAll(match -> {
            String abbreviation = match.group().toLowerCase(Locale.ROOT);
            switch (abbreviation) {
                case "prof":
                    return "profesor";
                case "dr":
                    return "doktor";
                case "mgr":
                    return "magister";
                case "inż":
                    return "inżynier";
                default:
                    throw new IllegalStateException("Unsupported abbreviation: " + abbreviation);
            }
        });
    }

    private static String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
