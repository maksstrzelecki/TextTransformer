package pl.put.poznan.transformer.logic;

import java.util.Locale;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

@FunctionalInterface
public interface TextTransformer {
    String transform(String text, String[] transforms);

    static TextTransformer sequential(Map<String, UnaryOperator<String>> operations) {
        Map<String, UnaryOperator<String>> registry = Map.copyOf(operations);
        return (text, transforms) -> {
            for (String name : transforms) {
                String key = name == null ? "" : name.trim().toLowerCase(Locale.ROOT);
                UnaryOperator<String> operation = registry.get(key);
                if (operation == null) {
                    throw new IllegalArgumentException("Unknown transformation: " + name);
                }
                text = operation.apply(text);
            }
            return text;
        };
    }

    static TextTransformer standard() {
        Pattern wordStart = Pattern.compile("(?<![\\p{L}\\p{M}])\\p{L}");
        Pattern repetitions = Pattern.compile("(?U)\\b(\\w+)\\b(?:\\s+\\1\\b)+");

        return sequential(Map.of(
                "upper", text -> text.toUpperCase(Locale.ROOT),
                "lower", text -> text.toLowerCase(Locale.ROOT),
                "capitalize", text -> wordStart.matcher(text)
                        .replaceAll(match -> match.group().toUpperCase(Locale.ROOT)),
                "remove-duplicates", text -> repetitions.matcher(text).replaceAll("$1")
        ));
    }
}
